class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Disable screenshot & screen recording
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

        // Load bundled PDF
        PdfRepository.openPdfFromAssets(this, "mybook.pdf")

        setContent {
            MaterialTheme {
                var showTOC by remember { mutableStateOf(false) }

                if (showTOC) {
                    TOCScreen(
                        pageCount = PdfRepository.getPageCount(),
                        onPageClick = { page ->
                            showTOC = false
                            PdfRepository.setCurrentPage(page)
                        },
                        onBack = { showTOC = false }
                    )
                } else {
                    PdfViewer(
                        pdfRepo = PdfRepository,
                        onOpenTOC = { showTOC = true }
                    )
                }
            }
        }
    }
}
