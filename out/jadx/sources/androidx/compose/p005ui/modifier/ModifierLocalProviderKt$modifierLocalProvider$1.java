package androidx.compose.p005ui.modifier;

import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.InspectorValueInfo;
import androidx.compose.runtime.State;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00028\u00008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"androidx/compose/ui/modifier/ModifierLocalProviderKt$modifierLocalProvider$1", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "c", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getKey", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", C14170v8.h.f104159W, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/State;", "getValue", "()Ljava/lang/Object;", "value", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModifierLocalProviderKt$modifierLocalProvider$1 extends InspectorValueInfo implements ModifierLocalProvider<Object> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ProvidableModifierLocal key;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final State value;

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
        return AbstractC1436b.m17024b(this, obj, function2);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ boolean mo2731c0(Function1 function1) {
        return AbstractC1436b.m17023a(this, function1);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalProvider
    public ProvidableModifierLocal getKey() {
        return this.key;
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalProvider
    public Object getValue() {
        return this.value.getValue();
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
        return AbstractC1435a.m16988a(this, modifier);
    }
}
