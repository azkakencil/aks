diff --git a/app/src/main/java/com/example/data/cloud/CloudLutRepository.kt b/app/src/main/java/com/example/data/cloud/CloudLutRepository.kt
index ebd45a9..3901063 100644
--- a/app/src/main/java/com/example/data/cloud/CloudLutRepository.kt
+++ b/app/src/main/java/com/example/data/cloud/CloudLutRepository.kt
@@ -314,7 +314,14 @@ class CloudLutRepository(private val context: Context) {
             return
         }
         val clientId = try {
-            uiContext.getString(R.string.default_web_client_id).also {
+            // Dicari lewat nama: resource ini hanya ada jika google-services.json memuat Web client.
+            val res = uiContext.resources
+            val resId = res.getIdentifier(
+                "default_web_client_id",
+                "string",
+                res.getResourcePackageName(R.string.app_name)
+            )
+            uiContext.getString(resId).also {
                 if (it.isBlank()) {
                     onError("Konfigurasi Google Sign-In belum ditemukan (default_web_client_id).")
                     return
