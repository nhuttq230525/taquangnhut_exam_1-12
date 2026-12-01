package vn.edu.ute.exam_12_1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    // 1. Khai báo các thành phần giao diện
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnThem: Button
    private lateinit var rvDon: RecyclerView
    private lateinit var txtDangChon: TextView

    // 2. Danh sách đơn hàng lưu trong RAM
    private val danhSachDon = mutableListOf<DonHang>()

    // 3. Adapter
    private lateinit var adapter: DonHangAdapter

    // 4. Bộ đếm mã đơn
    private var soThuTuDon = 1

    // 5. Lưu mã đơn đang chọn
    private var maDonDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Ánh xạ giao diện
        anhXa()

        // Khởi tạo RecyclerView
        khoiTaoRecyclerView()
        // Bắt sự kiện nút Thêm
        btnThem.setOnClickListener {
            themDon_2114()
        }
    }

    private fun anhXa() {
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnThem = findViewById(R.id.btnThem)
        rvDon = findViewById(R.id.rvDon)
        txtDangChon = findViewById(R.id.txtDangChon)
    }

    // Khởi tạo RecyclerView
    private fun khoiTaoRecyclerView() {

        adapter = DonHangAdapter(danhSachDon) { donHang ->
            // Lưu mã đơn đang chọn
            maDonDangChon = donHang.maDon_2114

            // Cập nhật nội dung đơn đang chọn
            txtDangChon.text =
                "Đơn đang chọn: ${donHang.maDon_2114} - ${donHang.tenKhach_2114}"
            // Mở dialog theo mã đơn
            hienThiChiTietTheoMa(donHang.maDon_2114)
        }
        rvDon.layoutManager = LinearLayoutManager(this)
        rvDon.adapter = adapter
    }
    // Chức năng thêm đơn hàng
    private fun themDon_2114() {

        // Bước 1: Chuẩn hóa tên khách
        val tenKhach = edtTenKhach.text.toString()
            .chuanHoaTen_2114()
        // Kiểm tra tên từ 2 đến 40 ký tự
        if (tenKhach.length !in 2..40) {

            edtTenKhach.error =
                "Tên khách phải từ 2 đến 40 ký tự"

            edtTenKhach.requestFocus()
            return
        }
        // Bước 2: Đọc số lượng
        val chuoiSoLuong = edtSoLuong.text.toString().trim()
        val soLuong = chuoiSoLuong.toIntOrNull()

        // Kiểm tra số lượng từ 1 đến 9
        if (soLuong == null || soLuong !in 1..9) {

            edtSoLuong.error =
                "Số ly phải là số nguyên từ 1 đến 9"

            edtSoLuong.requestFocus()
            return
        } edtSoLuong.error =
        "Số ly phải là số nguyên từ 1 đến 9"

        edtSoLuong.requestFocus()
        return
    }
    // Bước 3: Gọi extension viết tắt tên
    val tenVietTat = tenKhach.vietTatTen_2114()

    // Bước 4: Gọi helper phân loại
    val nhomPhanLoai =
        QuyTacDon_2114.phanLoai_2114(soLuong)
    // Bước 5: Tạo mã đơn
    val maDon =
        QuyTacDon_2114.taoMaDon_2114(soThuTuDon)
    // Bước 6: Tạo đối tượng DonHang
    val donHang = DonHang(
        maDon_2114 = maDon,
        tenKhach_2114 = tenKhach,
        soLuong_2114 = soLuong,
        tenVietTat_2114 = tenVietTat,
        nhomPhanLoai_2114 = nhomPhanLoai
    )
    // Bước 7: Thêm vào danh sách
    danhSachDon.add(donHang)

    // Tăng số thứ tự để không trùng mã
    soThuTuDon++
    // Bước 8: Cập nhật RecyclerView
    adapter.notifyItemInserted(danhSachDon.size - 1)

    // Bước 9: Xóa nội dung nhập
    edtTenKhach.text.clear()
    edtSoLuong.text.clear()
    // Xóa thông báo lỗi
    edtTenKhach.error = null
    edtSoLuong.error = null
}
// Tìm và hiển thị chi tiết theo mã đơn
private fun hienThiChiTietTheoMa(maDon: String) {

    // Tìm đơn hiện tại trong danh sách
    val donHang = danhSachDon.find {
        it.maDon_2114 == maDon
    } ?: return
    // Tạo giao diện dialog
    val view = layoutInflater.inflate(
        R.layout.dialog_chi_tiet,
        null
    )
    // Ánh xạ các TextView trong dialog
    val dlgMaDon: TextView =
        view.findViewById(R.id.dlgMaDon)

    val dlgTenKhach: TextView =
        view.findViewById(R.id.dlgTenKhach)

    val dlgSoLuong: TextView =
        view.findViewById(R.id.dlgSoLuong)
    val dlgVietTat: TextView =
        view.findViewById(R.id.dlgVietTat)

    val dlgPhanLoai: TextView =
        view.findViewById(R.id.dlgPhanLoai)

    val dlgTienGoc: TextView =
        view.findViewById(R.id.dlgTienGoc)
    val btnDong: Button =
        view.findViewById(R.id.btnDong)

    // Tính tiền gốc
    val tienGoc = donHang.soLuong_2114 * 10000

    val dinhDangTien = java.text.NumberFormat
        .getInstance(java.util.Locale("vi", "VN"))
        .format(tienGoc)
    // Hiển thị dữ liệu
    dlgMaDon.text = "Mã đơn: ${donHang.maDon_2114}"

    dlgTenKhach.text =
        "Tên khách: ${donHang.tenKhach_2114}"

    dlgSoLuong.text =
        "Số lượng ban đầu: ${donHang.soLuong_2114} ly"
    dlgVietTat.text ="Tên viết tắt: ${donHang.tenVietTat_2114}"

    dlgPhanLoai.text =
        "Nhóm phân loại: ${donHang.nhomPhanLoai_2114}"

    dlgTienGoc.text =
        "Tiền gốc: ${dinhDangTien}đ"
    // Tạo dialog
    val dialog = AlertDialog.Builder(this)
        .setView(view)
        .create()
    // Nút đóng
    btnDong.setOnClickListener {
        dialog.dismiss()
    }
    dialog.show()
}
}
