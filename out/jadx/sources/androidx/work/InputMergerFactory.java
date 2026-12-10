package androidx.work;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/work/InputMergerFactory;", "", "<init>", "()V", "", "className", "Landroidx/work/InputMerger;", "a", "(Ljava/lang/String;)Landroidx/work/InputMerger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class InputMergerFactory {
    /* JADX INFO: renamed from: a */
    public abstract InputMerger mo41892a(String className);

    /* JADX INFO: renamed from: b */
    public final InputMerger m41893b(String className) {
        Intrinsics.m151744j(className, "className");
        InputMerger inputMergerMo41892a = mo41892a(className);
        return inputMergerMo41892a == null ? InputMergerKt.m41894a(className) : inputMergerMo41892a;
    }
}
