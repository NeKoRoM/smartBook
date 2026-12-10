package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;

/* JADX INFO: loaded from: classes2.dex */
public final class zzffs {
    private final zzavc zza;

    @VisibleForTesting
    public zzffs(zzavc zzavcVar) {
        this.zza = zzavcVar;
    }

    private static final Uri zzb(Uri uri, String str) throws zzavd {
        if (uri != null) {
            try {
                try {
                    String host = uri.getHost();
                    String path = uri.getPath();
                    if (host != null && host.equals("ad.doubleclick.net") && path != null && path.contains(Word.TAGS_SPLITTER)) {
                        if (uri.toString().contains("dc_ms=")) {
                            throw new zzavd("Parameter already exists: dc_ms");
                        }
                        String string = uri.toString();
                        int iIndexOf = string.indexOf(";adurl");
                        if (iIndexOf != -1) {
                            int i3 = iIndexOf + 1;
                            StringBuilder sb = new StringBuilder(string.substring(0, i3));
                            sb.append("dc_ms");
                            sb.append(C14170v8.i.f104242b);
                            sb.append(str);
                            sb.append(Word.TAGS_SPLITTER);
                            sb.append((CharSequence) string, i3, string.length());
                            return Uri.parse(sb.toString());
                        }
                        String encodedPath = uri.getEncodedPath();
                        if (encodedPath == null) {
                            throw new UnsupportedOperationException();
                        }
                        int iIndexOf2 = string.indexOf(encodedPath);
                        StringBuilder sb2 = new StringBuilder(string.substring(0, encodedPath.length() + iIndexOf2));
                        sb2.append(Word.TAGS_SPLITTER);
                        sb2.append("dc_ms");
                        sb2.append(C14170v8.i.f104242b);
                        sb2.append(str);
                        sb2.append(Word.TAGS_SPLITTER);
                        sb2.append((CharSequence) string, iIndexOf2 + encodedPath.length(), string.length());
                        return Uri.parse(sb2.toString());
                    }
                } catch (NullPointerException unused) {
                }
            } catch (UnsupportedOperationException unused2) {
                throw new zzavd("Provided Uri is not in a valid state");
            }
        }
        if (uri.getQueryParameter("ms") != null) {
            throw new zzavd("Query parameter already exists: ms");
        }
        String string2 = uri.toString();
        int iIndexOf3 = string2.indexOf("&adurl");
        if (iIndexOf3 == -1) {
            iIndexOf3 = string2.indexOf("?adurl");
        }
        if (iIndexOf3 == -1) {
            return uri.buildUpon().appendQueryParameter("ms", str).build();
        }
        int i4 = iIndexOf3 + 1;
        StringBuilder sb3 = new StringBuilder(string2.substring(0, i4));
        sb3.append("ms");
        sb3.append(C14170v8.i.f104242b);
        sb3.append(str);
        sb3.append(C14170v8.i.f104244c);
        sb3.append((CharSequence) string2, i4, string2.length());
        return Uri.parse(sb3.toString());
    }

    public final Uri zza(Uri uri, Context context, View view, @Nullable Activity activity) throws zzavd {
        try {
            return zzb(uri, this.zza.zzc().zze(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new zzavd("Provided Uri is not in a valid state");
        }
    }
}
