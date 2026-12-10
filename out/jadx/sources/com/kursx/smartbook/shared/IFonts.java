package com.kursx.smartbook.shared;

import android.graphics.Typeface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/shared/IFonts;", "", "", "language", "Landroid/graphics/Typeface;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/graphics/Typeface;", "c", "()Landroid/graphics/Typeface;", "a", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface IFonts {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f117335a;

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/shared/IFonts$Companion;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f117335a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m108304a() {
            return "i";
        }
    }

    /* JADX INFO: renamed from: a */
    Typeface mo107256a();

    /* JADX INFO: renamed from: b */
    Typeface mo107257b(String language);

    /* JADX INFO: renamed from: c */
    Typeface mo107258c();
}
