object PdfRepository {
    private var pdfRenderer: PdfRenderer? = null
    private var currentPage: Int = 0

    fun openPdfFromAssets(context: Context, fileName: String) {
        val file = File(context.cacheDir, fileName)

        if (!file.exists()) {
            context.assets.open(fileName).use { input ->
                FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            }
        }

        val fileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
        pdfRenderer = PdfRenderer(fileDescriptor)
    }

    fun getPageCount(): Int {
        return pdfRenderer?.pageCount ?: 0
    }

    fun renderPage(pageIndex: Int): Bitmap {
        val page = pdfRenderer!!.openPage(pageIndex)
        val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
        page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
        page.close()
        return bitmap
    }

    fun setCurrentPage(page: Int) {
        currentPage = page
    }

    fun getCurrentPage() = currentPage
}
