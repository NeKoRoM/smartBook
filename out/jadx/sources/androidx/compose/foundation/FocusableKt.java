package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.ModifierNodeElement;
import androidx.compose.p005ui.platform.InspectableModifier;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\n\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "a", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/platform/InspectableModifier;", "Landroidx/compose/ui/platform/InspectableModifier;", "focusGroupInspectorInfo", "androidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1;", "FocusableInNonTouchModeElement", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusableKt {

    /* JADX INFO: renamed from: a */
    private static final InspectableModifier f5797a;

    /* JADX INFO: renamed from: b */
    private static final FocusableKt$FocusableInNonTouchModeElement$1 f5798b;

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1] */
    static {
        f5797a = new InspectableModifier(InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.FocusableKt$special$$inlined$debugInspectorInfo$1
            /* JADX INFO: renamed from: b */
            public final void m4067b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("focusGroup");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4067b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a());
        f5798b = new ModifierNodeElement<FocusableInNonTouchMode>() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            @Override // androidx.compose.p005ui.node.ModifierNodeElement
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public FocusableInNonTouchMode mo2836a() {
                return new FocusableInNonTouchMode();
            }

            @Override // androidx.compose.p005ui.node.ModifierNodeElement
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo2837b(FocusableInNonTouchMode node) {
            }

            public boolean equals(Object other) {
                return this == other;
            }

            public int hashCode() {
                return Focusable_androidKt.m4072a(this);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final Modifier m4062a(Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource) {
        return modifier.mo2732j0(z2 ? new FocusableElement(mutableInteractionSource) : Modifier.INSTANCE);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m4063b(Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        if ((i3 & 2) != 0) {
            mutableInteractionSource = null;
        }
        return m4062a(modifier, z2, mutableInteractionSource);
    }
}
