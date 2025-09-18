@Composable
fun PdfViewer(pdfRepo: PdfRepository, onOpenTOC: () -> Unit) {
    val pageCount = pdfRepo.getPageCount()
    var currentPage by remember { mutableStateOf(pdfRepo.getCurrentPage()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PDF Viewer") },
                actions = {
                    TextButton(onClick = onOpenTOC) { Text("TOC") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            val bitmap: Bitmap = pdfRepo.renderPage(currentPage)
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "PDF Page",
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            ) {
                Button(
                    onClick = { if (currentPage > 0) currentPage-- },
                    enabled = currentPage > 0
                ) { Text("Prev") }

                Text("${currentPage + 1} / $pageCount")

                Button(
                    onClick = { if (currentPage < pageCount - 1) currentPage++ },
                    enabled = currentPage < pageCount - 1
                ) { Text("Next") }
            }
        }
    }
}
