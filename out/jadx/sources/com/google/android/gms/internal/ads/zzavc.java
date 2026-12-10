package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;

/* JADX INFO: loaded from: classes7.dex */
public final class zzavc {
    private static final String[] zza = {"/aclk", "/pcs/click", "/dbm/clk"};
    private final String zzb = "ad.doubleclick.net";
    private final String[] zzc = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private final zzaux zzd;

    @Deprecated
    public zzavc(zzaux zzauxVar) {
        this.zzd = zzauxVar;
    }

    private final Uri zzg(Uri uri, String str) throws zzavd {
        try {
            if (uri == null) {
                throw null;
            }
            try {
                if (uri.getHost().equals(this.zzb) && uri.getPath().contains(Word.TAGS_SPLITTER)) {
                    if (uri.toString().contains("dc_ms=")) {
                        throw new zzavd("Parameter already exists: dc_ms");
                    }
                    String string = uri.toString();
                    int iIndexOf = string.indexOf(";adurl");
                    if (iIndexOf != -1) {
                        int i3 = iIndexOf + 1;
                        return Uri.parse(string.substring(0, i3) + "dc_ms" + C14170v8.i.f104242b + str + Word.TAGS_SPLITTER + string.substring(i3));
                    }
                    String encodedPath = uri.getEncodedPath();
                    int iIndexOf2 = string.indexOf(encodedPath);
                    return Uri.parse(string.substring(0, encodedPath.length() + iIndexOf2) + Word.TAGS_SPLITTER + "dc_ms" + C14170v8.i.f104242b + str + Word.TAGS_SPLITTER + string.substring(iIndexOf2 + encodedPath.length()));
                }
            } catch (NullPointerException unused) {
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
            return Uri.parse(string2.substring(0, i4) + "ms" + C14170v8.i.f104242b + str + C14170v8.i.f104244c + string2.substring(i4));
        } catch (UnsupportedOperationException unused2) {
            throw new zzavd("Provided Uri is not in a valid state");
        }
    }

    @Deprecated
    public final Uri zza(Uri uri, Context context, View view, Activity activity) throws zzavd {
        try {
            return zzg(uri, this.zzd.zze(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new zzavd("Provided Uri is not in a valid state");
        }
    }

    @Deprecated
    public final Uri zzb(Uri uri, Context context) throws zzavd {
        return zzg(uri, this.zzd.zzf(context));
    }

    @Deprecated
    public final zzaux zzc() {
        return this.zzd;
    }

    @Deprecated
    public final void zzd(MotionEvent motionEvent) {
        this.zzd.zzk(motionEvent);
    }

    public final boolean zze(Uri uri) {
        if (zzf(uri)) {
            String[] strArr = zza;
            for (int i3 = 0; i3 < 3; i3++) {
                if (uri.getPath().endsWith(strArr[i3])) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean zzf(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            String[] strArr = this.zzc;
            for (int i3 = 0; i3 < 3; i3++) {
                if (host.endsWith(strArr[i3])) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }
}
