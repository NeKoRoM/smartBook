package androidx.compose.p005ui.semantics;

import androidx.compose.p005ui.ExperimentalComposeUiApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@ExperimentalComposeUiApi
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertiesAndroid;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "a", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "getTestTagsAsResourceId$annotations", "TestTagsAsResourceId", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SemanticsPropertiesAndroid {

    /* JADX INFO: renamed from: a */
    public static final SemanticsPropertiesAndroid f29619a = new SemanticsPropertiesAndroid();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SemanticsPropertyKey TestTagsAsResourceId = new SemanticsPropertyKey("TestTagsAsResourceId", false, new Function2<Boolean, Boolean, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesAndroid$TestTagsAsResourceId$1
        /* JADX INFO: renamed from: b */
        public final Boolean m21841b(Boolean bool, boolean z2) {
            return bool;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m21841b((Boolean) obj, ((Boolean) obj2).booleanValue());
        }
    });

    /* JADX INFO: renamed from: c */
    public static final int f29621c = 8;

    private SemanticsPropertiesAndroid() {
    }

    /* JADX INFO: renamed from: a */
    public final SemanticsPropertyKey m21840a() {
        return TestTagsAsResourceId;
    }
}
