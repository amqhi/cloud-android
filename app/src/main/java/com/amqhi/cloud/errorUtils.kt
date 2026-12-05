
package com.amqhi.cloud

import android.content.Context
import android.widget.Toast

fun showExportFailure(context: Context) {
    Toast.makeText(context, R.string.file_viewer_export_failure, Toast.LENGTH_SHORT).show()
}