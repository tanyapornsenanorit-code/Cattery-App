package com.example.projectmobile

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class ChatActivity : AppCompatActivity() {
    private lateinit var chatRecyclerView: RecyclerView
    private lateinit var edtMessage: EditText
    private lateinit var btnSend: CardView
    private lateinit var messageAdapter: ChatAdapter
    private lateinit var messageList: ArrayList<ChatMessage>
    private lateinit var databaseReference: DatabaseReference
    private val currentUserId = "user_001"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        chatRecyclerView = findViewById(R.id.chatRecyclerView)
        edtMessage = findViewById(R.id.edtMessage)
        btnSend = findViewById(R.id.btnSend)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        messageList = ArrayList()
        messageAdapter = ChatAdapter(messageList, currentUserId)
        val layoutManager = LinearLayoutManager(this)
        layoutManager.stackFromEnd = true
        chatRecyclerView.layoutManager = layoutManager
        chatRecyclerView.adapter = messageAdapter

        // เชื่อมต่อฐานข้อมูลโซนสิงคโปร์
        databaseReference = FirebaseDatabase.getInstance("https://project-mobile-5eea7-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference("Chats")

        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                messageList.clear()
                for (postSnapshot in snapshot.children) {
                    val message = postSnapshot.getValue(ChatMessage::class.java)
                    if (message != null) {
                        messageList.add(message)
                    }
                }
                messageAdapter.notifyDataSetChanged()
                if(messageList.isNotEmpty()){
                    chatRecyclerView.scrollToPosition(messageList.size - 1)
                }
            }
            override fun onCancelled(error: DatabaseError) {}
        })

        btnSend.setOnClickListener {
            val messageText = edtMessage.text.toString().trim()
            if (messageText.isNotEmpty()) {
                sendMessage(messageText)
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun sendMessage(messageText: String) {
        val messageId = databaseReference.push().key ?: return

        val chatMessage = ChatMessage(messageId, messageText, currentUserId, System.currentTimeMillis())

        databaseReference.child(messageId).setValue(chatMessage)
            .addOnSuccessListener {
                edtMessage.text.clear()
            }
    }
}