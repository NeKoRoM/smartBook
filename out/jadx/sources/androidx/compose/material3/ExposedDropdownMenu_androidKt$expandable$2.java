package androidx.compose.material3;

import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class ExposedDropdownMenu_androidKt$expandable$2 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String f17985g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ boolean f17986h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ String f17987i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f17988j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ String f17989k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ Function0 f17990l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SoftwareKeyboardController f17991m;

    /* JADX INFO: renamed from: b */
    public final void m11741b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        if (MenuAnchorType.m12023g(this.f17985g, MenuAnchorType.INSTANCE.m12029c())) {
            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
            SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, this.f17986h ? this.f17987i : this.f17988j);
            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, this.f17989k);
        } else {
            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21696c());
        }
        final Function0 function0 = this.f17990l;
        final String str = this.f17985g;
        final SoftwareKeyboardController softwareKeyboardController = this.f17991m;
        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                SoftwareKeyboardController softwareKeyboardController2;
                function0.invoke();
                if (MenuAnchorType.m12023g(str, MenuAnchorType.INSTANCE.m12027a()) && (softwareKeyboardController2 = softwareKeyboardController) != null) {
                    softwareKeyboardController2.show();
                }
                return Boolean.TRUE;
            }
        }, 1, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m11741b((SemanticsPropertyReceiver) obj);
        return Unit.f175455a;
    }
}
