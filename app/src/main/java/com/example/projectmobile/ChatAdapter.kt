package com.example.projectmobile

    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import android.widget.TextView
    import androidx.recyclerview.widget.RecyclerView
    import java.text.SimpleDateFormat
    import java.util.*
    import kotlin.collections.ArrayList

    class ChatAdapter(
        private val messageList: ArrayList<ChatMessage>,
        private val currentUserId: String
    ) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

        // กำหนดรหัสให้ฝั่งซ้ายและขวา
        private val ITEM_RECEIVE = 1 // ซ้าย (ฟาร์ม)
        private val ITEM_SENT = 2    // ขวา (เรา)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            return if (viewType == ITEM_SENT) {
                // ถ้าเป็นข้อความเรา ให้ใช้ไฟล์ item_chat_right
                val view: View = LayoutInflater.from(parent.context)
                    .inflate(R.layout.itemchat_right, parent, false)
                SentViewHolder(view)
            } else {
                // ถ้าเป็นข้อความฟาร์ม ให้ใช้ไฟล์ item_chat_left
                val view: View = LayoutInflater.from(parent.context)
                    .inflate(R.layout.itemchat_left, parent, false)
                ReceiveViewHolder(view)
            }
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            val currentMessage = messageList[position]

            // แปลงเวลา Timestamp ให้เป็นรูปแบบ ชั่วโมง:นาที (เช่น 10:00)
            val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
            val timeString = timeFormat.format(Date(currentMessage.timestamp))

            // นำข้อความและเวลาไปใส่ในกล่อง UI
            if (holder.javaClass == SentViewHolder::class.java) {
                val viewHolder = holder as SentViewHolder
                viewHolder.sentMessage.text = currentMessage.text
                viewHolder.sentTime.text = timeString
            } else {
                val viewHolder = holder as ReceiveViewHolder
                viewHolder.receiveMessage.text = currentMessage.text
                viewHolder.receiveTime.text = timeString
            }
        }

        override fun getItemViewType(position: Int): Int {
            val currentMessage = messageList[position]
            // เช็กว่า ID คนส่ง ตรงกับ ID ของเราไหม ถ้าตรง = เราพิมพ์ (ขวา) ถ้าไม่ตรง = เขาพิมพ์ (ซ้าย)
            return if (currentMessage.senderId == currentUserId) {
                ITEM_SENT
            } else {
                ITEM_RECEIVE
            }
        }

        override fun getItemCount(): Int {
            return messageList.size
        }

        // กล่องสำหรับหา ID ของ UI ฝั่งขวา (เรา)
        class SentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val sentMessage: TextView = itemView.findViewById(R.id.tvMessageRight)
            val sentTime: TextView = itemView.findViewById(R.id.tvTimeRight)
        }

        // กล่องสำหรับหา ID ของ UI ฝั่งซ้าย (ฟาร์ม)
        class ReceiveViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val receiveMessage: TextView = itemView.findViewById(R.id.tvMessageLeft)
            val receiveTime: TextView = itemView.findViewById(R.id.tvTimeLeft)
        }
    }
