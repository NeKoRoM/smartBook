package androidx.compose.p005ui.modifier;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000e\u001a\u00020\r2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R/\u0010\u0007\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/modifier/SingleLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocal;", C14170v8.h.f104159W, "<init>", "(Landroidx/compose/ui/modifier/ModifierLocal;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "", "c", "(Landroidx/compose/ui/modifier/ModifierLocal;Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "", "a", "(Landroidx/compose/ui/modifier/ModifierLocal;)Z", "Landroidx/compose/ui/modifier/ModifierLocal;", "", "<set-?>", "Landroidx/compose/runtime/MutableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SingleLocalMap extends ModifierLocalMap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ModifierLocal key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState value;

    public SingleLocalMap(ModifierLocal modifierLocal) {
        super(null);
        this.key = modifierLocal;
        this.value = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
    }

    /* JADX INFO: renamed from: d */
    private final Object m19898d() {
        return this.value.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final void m19899e(Object obj) {
        this.value.setValue(obj);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalMap
    /* JADX INFO: renamed from: a */
    public boolean mo19881a(ModifierLocal key) {
        return key == this.key;
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalMap
    /* JADX INFO: renamed from: b */
    public Object mo19882b(ModifierLocal key) {
        if (!(key == this.key)) {
            InlineClassHelperKt.m19569b("Check failed.");
        }
        Object objM19898d = m19898d();
        if (objM19898d == null) {
            return null;
        }
        return objM19898d;
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalMap
    /* JADX INFO: renamed from: c */
    public void mo19883c(ModifierLocal key, Object value) {
        if (!(key == this.key)) {
            InlineClassHelperKt.m19569b("Check failed.");
        }
        m19899e(value);
    }
}
