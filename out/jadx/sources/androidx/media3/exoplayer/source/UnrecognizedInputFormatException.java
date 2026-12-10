package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class UnrecognizedInputFormatException extends ParserException {

    /* JADX INFO: renamed from: d */
    public final Uri f42900d;

    public UnrecognizedInputFormatException(String str, Uri uri) {
        super(str, null, false, 1);
        this.f42900d = uri;
    }
}
