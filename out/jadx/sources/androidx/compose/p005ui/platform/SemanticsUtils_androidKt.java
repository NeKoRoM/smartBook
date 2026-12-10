package androidx.compose.p005ui.platform;

import android.graphics.Region;
import android.view.View;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutInfo;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.semantics.AccessibilityAction;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsActions;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.semantics.SemanticsOwner;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.viewinterop.AndroidViewHolder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010#\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsConfiguration;", "configuration", "Landroidx/compose/ui/text/TextLayoutResult;", "e", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Landroidx/compose/ui/text/TextLayoutResult;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Ljava/lang/Float;", "", "Landroidx/compose/ui/platform/ScrollObservationScope;", "", "id", "a", "(Ljava/util/List;I)Landroidx/compose/ui/platform/ScrollObservationScope;", "Landroidx/compose/ui/semantics/Role;", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/ui/semantics/SemanticsNode;", "", "f", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/View;", "g", "(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;", "Landroidx/compose/ui/semantics/SemanticsOwner;", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/semantics/SemanticsOwner;)Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Rect;", "getDefaultFakeNodeBounds", "()Landroidx/compose/ui/geometry/Rect;", "DefaultFakeNodeBounds", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SemanticsUtils_androidKt {

    /* JADX INFO: renamed from: a */
    private static final Rect f29267a = new Rect(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: a */
    public static final ScrollObservationScope m21390a(List list, int i3) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((ScrollObservationScope) list.get(i4)).getSemanticsNodeId() == i3) {
                return (ScrollObservationScope) list.get(i4);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final IntObjectMap m21391b(SemanticsOwner semanticsOwner) {
        SemanticsNode semanticsNodeM21793a = semanticsOwner.m21793a();
        MutableIntObjectMap mutableIntObjectMapM2286c = IntObjectMapKt.m2286c();
        if (semanticsNodeM21793a.getLayoutNode().mo19670p() && semanticsNodeM21793a.getLayoutNode().m20171L0()) {
            Rect rectM21763i = semanticsNodeM21793a.m21763i();
            m21392c(new Region(Math.round(rectM21763i.m17496o()), Math.round(rectM21763i.m17499r()), Math.round(rectM21763i.m17497p()), Math.round(rectM21763i.m17490i())), semanticsNodeM21793a, mutableIntObjectMapM2286c, semanticsNodeM21793a, new Region());
        }
        return mutableIntObjectMapM2286c;
    }

    /* JADX INFO: renamed from: c */
    private static final void m21392c(Region region, SemanticsNode semanticsNode, MutableIntObjectMap mutableIntObjectMap, SemanticsNode semanticsNode2, Region region2) {
        LayoutInfo layoutInfoM21769p;
        boolean z2 = (semanticsNode2.getLayoutNode().mo19670p() && semanticsNode2.getLayoutNode().m20171L0()) ? false : true;
        if (!region.isEmpty() || semanticsNode2.getId() == semanticsNode.getId()) {
            if (!z2 || semanticsNode2.getIsFake()) {
                Rect rectM21775v = semanticsNode2.m21775v();
                int iRound = Math.round(rectM21775v.m17496o());
                int iRound2 = Math.round(rectM21775v.m17499r());
                int iRound3 = Math.round(rectM21775v.m17497p());
                int iRound4 = Math.round(rectM21775v.m17490i());
                region2.set(iRound, iRound2, iRound3, iRound4);
                int id = semanticsNode2.getId() == semanticsNode.getId() ? -1 : semanticsNode2.getId();
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (semanticsNode2.getIsFake()) {
                        SemanticsNode semanticsNodeM21771r = semanticsNode2.m21771r();
                        Rect rectM21763i = (semanticsNodeM21771r == null || (layoutInfoM21769p = semanticsNodeM21771r.m21769p()) == null || !layoutInfoM21769p.mo19670p()) ? f29267a : semanticsNodeM21771r.m21763i();
                        mutableIntObjectMap.m2401t(id, new SemanticsNodeWithAdjustedBounds(semanticsNode2, new android.graphics.Rect(Math.round(rectM21763i.m17496o()), Math.round(rectM21763i.m17499r()), Math.round(rectM21763i.m17497p()), Math.round(rectM21763i.m17490i()))));
                        return;
                    } else {
                        if (id == -1) {
                            mutableIntObjectMap.m2401t(id, new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                mutableIntObjectMap.m2401t(id, new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                List listM21773t = semanticsNode2.m21773t();
                for (int size = listM21773t.size() - 1; -1 < size; size--) {
                    m21392c(region, semanticsNode, mutableIntObjectMap, (SemanticsNode) listM21773t.get(size), region2);
                }
                if (m21395f(semanticsNode2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Float m21393d(SemanticsConfiguration semanticsConfiguration) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfiguration, SemanticsActions.f29525a.m21712h());
        if (accessibilityAction == null || (function1 = (Function1) accessibilityAction.getAction()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    /* JADX INFO: renamed from: e */
    public static final TextLayoutResult m21394e(SemanticsConfiguration semanticsConfiguration) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.m21744a(semanticsConfiguration, SemanticsActions.f29525a.m21713i());
        if (accessibilityAction == null || (function1 = (Function1) accessibilityAction.getAction()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (TextLayoutResult) arrayList.get(0);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m21395f(SemanticsNode semanticsNode) {
        return semanticsNode.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || semanticsNode.getUnmergedConfig().m21734f();
    }

    /* JADX INFO: renamed from: g */
    public static final View m21396g(AndroidViewsHandler androidViewsHandler, int i3) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LayoutNode) ((Map.Entry) next).getKey()).getSemanticsId() != i3);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final String m21397h(int i3) {
        Role.Companion companion = Role.INSTANCE;
        if (Role.m21690k(i3, companion.m21694a())) {
            return "android.widget.Button";
        }
        if (Role.m21690k(i3, companion.m21695b())) {
            return "android.widget.CheckBox";
        }
        if (Role.m21690k(i3, companion.m21698e())) {
            return "android.widget.RadioButton";
        }
        if (Role.m21690k(i3, companion.m21697d())) {
            return "android.widget.ImageView";
        }
        if (Role.m21690k(i3, companion.m21696c())) {
            return "android.widget.Spinner";
        }
        return null;
    }
}
