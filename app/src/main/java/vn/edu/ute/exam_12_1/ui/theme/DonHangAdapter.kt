package vn.edu.ute.exam_12_1.ui.theme

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import vn.edu.ute.exam_12_1.R
import java.text.NumberFormat
import java.util.Locale

class DonHangAdapter(
    private val danhSach: MutableList<DonHang>,
    private val onItemClick: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder>() {
    // ViewHolder quản lý các thành phần của một dòng
    class DonHangViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val txtMaDon: TextView =
            itemView.findViewById(R.id.txtMaDon)

        val txtTenKhach: TextView =
            itemView.findViewById(R.id.txtTenKhach)
        val txtSoLuong: TextView =
            itemView.findViewById(R.id.txtSoLuong)

        val txtTienGoc: TextView =
            itemView.findViewById(R.id.txtTienGoc)
    }

    // Tạo giao diện cho một dòng
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DonHangViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_don_hang, parent, false)

        return DonHangViewHolder(view)
    }
    // Đưa dữ liệu vào từng dòng
    override fun onBindViewHolder(
        holder: DonHangViewHolder,
        position: Int
    ) {
        val donHang = danhSach[position]

        val tienGoc = donHang.soLuong_2114 * 10000

        val dinhDangTien = NumberFormat.getInstance(
            Locale("vi", "VN")
        ).format(tienGoc)
        holder.txtMaDon.text =
            "Mã đơn: ${donHang.maDon_2114}"

        holder.txtTenKhach.text =
            "Tên khách: ${donHang.tenKhach_2114}"
        holder.txtSoLuong.text =
            "Số lượng: ${donHang.soLuong_2114} ly"

        holder.txtTienGoc.text =
            "Tiền gốc: ${dinhDangTien}đ"
        // Bắt sự kiện chọn dòng
        holder.itemView.setOnClickListener {
            onItemClick(donHang)
        }
    }
    // Trả về số lượng dòng
    override fun getItemCount(): Int {
        return danhSach.size
    }
}

