package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.semantics.AccessibilityAction;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.semantics.SemanticsProperties;
import androidx.compose.p005ui.semantics.SemanticsPropertyKey;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.json.C13588if;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\u001a)\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0002*\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\b\u001a!\u0010\u0011\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0016\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\b\"\u0018\u0010\u0018\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\b¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "selector", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/semantics/SemanticsNode;", "i", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "oldConfig", C13832nb.f102296q, "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsConfiguration;)Z", "j", "Landroidx/compose/ui/semantics/AccessibilityAction;", "", "other", "h", "(Landroidx/compose/ui/semantics/AccessibilityAction;Ljava/lang/Object;)Z", "m", "isVisible$annotations", "(Landroidx/compose/ui/semantics/SemanticsNode;)V", C13588if.f100689k, "l", "isRtl", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidComposeViewAccessibilityDelegateCompat_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m21044h(AccessibilityAction accessibilityAction, Object obj) {
        if (accessibilityAction == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityAction)) {
            return false;
        }
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj;
        if (!Intrinsics.m151739e(accessibilityAction.getLabel(), accessibilityAction2.getLabel())) {
            return false;
        }
        if (accessibilityAction.getAction() != null || accessibilityAction2.getAction() == null) {
            return accessibilityAction.getAction() == null || accessibilityAction2.getAction() != null;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m21045i(SemanticsNode semanticsNode) {
        return !semanticsNode.m21767n().m21733d(SemanticsProperties.f29582a.m21808f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m21046j(SemanticsNode semanticsNode) {
        SemanticsConfiguration unmergedConfig = semanticsNode.getUnmergedConfig();
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        if (unmergedConfig.m21733d(semanticsProperties.m21809g()) && !Intrinsics.m151739e(SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), semanticsProperties.m21811i()), Boolean.TRUE)) {
            return true;
        }
        LayoutNode layoutNodeM21047k = m21047k(semanticsNode.getLayoutNode(), new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1
            /* JADX WARN: Code duplicated, block: B:9:0x001a  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(LayoutNode layoutNode) {
                boolean z2;
                SemanticsConfiguration semanticsConfigurationM20162I = layoutNode.m20162I();
                if (semanticsConfigurationM20162I != null) {
                    z2 = semanticsConfigurationM20162I.getIsMergingSemanticsOfDescendants() && semanticsConfigurationM20162I.m21733d(SemanticsProperties.f29582a.m21809g());
                }
                return Boolean.valueOf(z2);
            }
        });
        if (layoutNodeM21047k != null) {
            SemanticsConfiguration semanticsConfigurationM20162I = layoutNodeM21047k.m20162I();
            if (!(semanticsConfigurationM20162I != null ? Intrinsics.m151739e(SemanticsConfigurationKt.m21744a(semanticsConfigurationM20162I, semanticsProperties.m21811i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final LayoutNode m21047k(LayoutNode layoutNode, Function1 function1) {
        for (LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0(); layoutNodeM20224p0 != null; layoutNodeM20224p0 = layoutNodeM20224p0.m20224p0()) {
            if (((Boolean) function1.invoke(layoutNodeM20224p0)).booleanValue()) {
                return layoutNodeM20224p0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m21048l(SemanticsNode semanticsNode) {
        return semanticsNode.m21769p().getLayoutDirection() == LayoutDirection.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m21049m(SemanticsNode semanticsNode) {
        return (semanticsNode.m21778z() || semanticsNode.getUnmergedConfig().m21733d(SemanticsProperties.f29582a.m21816n())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m21050n(SemanticsNode semanticsNode, SemanticsConfiguration semanticsConfiguration) {
        Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it = semanticsConfiguration.iterator();
        while (it.hasNext()) {
            if (!semanticsNode.m21767n().m21733d(it.next().getKey())) {
                return true;
            }
        }
        return false;
    }
}
