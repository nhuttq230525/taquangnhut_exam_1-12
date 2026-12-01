package vn.edu.ute.exam_12_1.ui.theme

fun String.chuanHoaTen_2114() : String {
    return this.trim()
}

fun String.vietTatTen_2114() : String {
    return  this.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString("") {
            it.first().uppercase()
        }
}

object QuyTacDon_2114 {

    // Tạo mã đơn hàng
    fun taoMaDon_2114(soThuTu: Int): String {
        return "D$soThuTu"
    }

    fun phanLoai_2114(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lớn"
            else -> "Không hợp lệ"
        }
    }
}