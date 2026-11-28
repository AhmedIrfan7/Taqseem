package com.fast.taqseem

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NoticeAdapter(var ls: ArrayList<Notice>, var c: NotificationsActivity) : RecyclerView.Adapter<NoticeAdapter.MyViewHolder>() {

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var row: LinearLayout = itemView.findViewById(R.id.row)
        var icon: ImageView = itemView.findViewById(R.id.icon)
        var title: TextView = itemView.findViewById(R.id.title)
        var time: TextView = itemView.findViewById(R.id.time)
        var dot: View = itemView.findViewById(R.id.dot)
        var body: TextView = itemView.findViewById(R.id.body)
        var divider: View = itemView.findViewById(R.id.divider)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        var v = LayoutInflater.from(c).inflate(R.layout.row_notification, parent, false)
        return MyViewHolder(v)
    }

    override fun getItemCount(): Int {
        return ls.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        var notice = ls[position]

        holder.icon.setImageResource(R.drawable.ic_megaphone)
        holder.icon.imageTintList = c.getColorStateList(R.color.blue)
        holder.icon.backgroundTintList = c.getColorStateList(R.color.blue_soft)
        if (notice.ref == "sent") {
            holder.title.text = c.getString(R.string.notif_ann_title)
        } else {
            holder.title.text = c.getString(R.string.ann_from, notice.fromName)
        }
        holder.body.text = notice.text

        if (dateOf(notice.createdAt) == today()) {
            holder.time.text = showClock(c, notice.createdAt)
        } else {
            holder.time.text = showTime(c, notice.createdAt)
        }

        if (notice.seen) {
            holder.dot.visibility = View.INVISIBLE
        } else {
            holder.dot.visibility = View.VISIBLE
        }

        if (position == ls.size - 1) {
            holder.divider.visibility = View.GONE
        } else {
            holder.divider.visibility = View.VISIBLE
        }

        holder.row.setOnClickListener {
            c.openNotice(notice)
        }
    }
}
