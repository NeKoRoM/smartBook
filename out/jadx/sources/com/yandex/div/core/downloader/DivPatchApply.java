package com.yandex.div.core.downloader;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.divs.gallery.DivGalleryAdapter;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.Div;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivGrid;
import com.yandex.div2.DivPager;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\b\u0006\b\u0000\u0018\u0000 V2\u00020\u0001:\u0001WB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\t*\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J+\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u000eJ\u001b\u0010)\u001a\u00020&*\u00020&2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020+2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010.J=\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010/\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000602H\u0002¢\u0006\u0004\b4\u00105J?\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\t*\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u00101\u001a\u0002002\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000602H\u0002¢\u0006\u0004\b6\u00107J-\u0010:\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u0006082\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;Jc\u0010A\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u0006082\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010>\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t\u0012\u0004\u0012\u00020\u00060=2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060?H\u0002¢\u0006\u0004\bA\u0010BJ)\u0010H\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u000200H\u0002¢\u0006\u0004\bH\u0010IJ#\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\u000bJ/\u0010N\u001a\u0004\u0018\u00010\u00062\u0006\u0010K\u001a\u00020C2\u0006\u0010L\u001a\u00020\u00062\u0006\u0010M\u001a\u0002002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u0002000R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, m150671d2 = {"Lcom/yandex/div/core/downloader/DivPatchApply;", "", "Lcom/yandex/div/core/downloader/DivPatchMap;", "patch", "<init>", "(Lcom/yandex/div/core/downloader/DivPatchMap;)V", "Lcom/yandex/div2/Div;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "l", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "divs", C13832nb.f102296q, "(Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", TtmlNode.TAG_P, "(Lcom/yandex/div2/Div;)Ljava/util/List;", "Lcom/yandex/div2/DivContainer;", TtmlNode.TAG_DIV, "Lcom/yandex/div2/Div$Container;", "f", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div$Container;", "Lcom/yandex/div2/DivGrid;", "Lcom/yandex/div2/Div$Grid;", "h", "(Lcom/yandex/div2/DivGrid;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div$Grid;", "Lcom/yandex/div2/DivGallery;", "Lcom/yandex/div2/Div$Gallery;", "g", "(Lcom/yandex/div2/DivGallery;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div$Gallery;", "Lcom/yandex/div2/DivPager;", "Lcom/yandex/div2/Div$Pager;", "i", "(Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div$Pager;", "Lcom/yandex/div2/DivState;", "Lcom/yandex/div2/Div$State;", "j", "(Lcom/yandex/div2/DivState;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div$State;", "Lcom/yandex/div2/DivState$State;", "states", "o", "x", "(Lcom/yandex/div2/DivState$State;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/DivState$State;", "Lcom/yandex/div2/DivTabs;", "Lcom/yandex/div2/Div$Tabs;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div2/DivTabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div$Tabs;", "currentDiv", "", "idToFind", "", "currentPath", "u", "(Lcom/yandex/div2/Div;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;Ljava/util/List;)Ljava/util/List;", "v", "(Ljava/util/List;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;Ljava/util/List;)Ljava/util/List;", "", "pathIterator", "s", "(Lcom/yandex/div2/Div;Ljava/util/Iterator;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div;", "items", "Lkotlin/Function1;", "createPatchedDiv", "Lkotlin/Function0;", "patchDiv", "r", "(Lcom/yandex/div2/Div;Ljava/util/List;Ljava/util/Iterator;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/yandex/div2/Div;", "Landroid/view/View;", "currentView", "Lcom/yandex/div2/DivBase;", "divWithPatchedChild", "patchedChildId", CampaignEx.JSON_KEY_AD_Q, "(Landroid/view/View;Lcom/yandex/div2/DivBase;Ljava/lang/String;)Landroid/view/View;", "m", "parentView", "parentDiv", "idToPatch", "t", "(Landroid/view/View;Lcom/yandex/div2/Div;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/Div;", "a", "Lcom/yandex/div/core/downloader/DivPatchMap;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "appliedPatches", "c", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivPatchApply {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivPatchMap patch;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Set appliedPatches;

    public DivPatchApply(DivPatchMap patch) {
        Intrinsics.m151744j(patch, "patch");
        this.patch = patch;
        this.appliedPatches = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final Div.Container m120317f(DivContainer div, ExpressionResolver resolver) {
        return new Div.Container(DivContainer.m125147f0(div, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m120324n(div.items, resolver), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2097153, 8191, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final Div.Gallery m120318g(DivGallery div, ExpressionResolver resolver) {
        return new Div.Gallery(DivGallery.m125949s0(div, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m120324n(div.items, resolver), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -262145, 511, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final Div.Grid m120319h(DivGrid div, ExpressionResolver resolver) {
        return new Div.Grid(DivGrid.m126280d0(div, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m120324n(div.items, resolver), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -524289, 127, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final Div.Pager m120320i(DivPager div, ExpressionResolver resolver) {
        return new Div.Pager(DivPager.m127304e0(div, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m120324n(div.items, resolver), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65537, 127, null));
    }

    /* JADX INFO: renamed from: j */
    private final Div.State m120321j(DivState div, ExpressionResolver resolver) {
        return new Div.State(DivState.m128385a0(div, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, m120325o(div.states, resolver), null, null, null, null, null, null, null, null, null, null, null, null, null, -2097153, 7, null));
    }

    /* JADX INFO: renamed from: k */
    private final Div.Tabs m120322k(DivTabs div, ExpressionResolver resolver) {
        ArrayList arrayList = new ArrayList();
        for (DivTabs.Item item : div.items) {
            List listM120323l = m120323l(item.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, resolver);
            if (listM120323l.size() == 1) {
                arrayList.add(new DivTabs.Item((Div) listM120323l.get(0), item.title, item.titleClickAction));
            } else {
                KLog kLog = KLog.f135483a;
                if (kLog.m123249a(Severity.ERROR)) {
                    kLog.m123250b(6, "DivPatchApply", "Unable to patch tab because there is more than 1 div in the patch");
                }
                arrayList.add(item);
            }
        }
        return new Div.Tabs(DivTabs.m128577j0(div, null, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayList, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -16385, 511, null));
    }

    /* JADX INFO: renamed from: l */
    private final List m120323l(Div div, ExpressionResolver expressionResolver) {
        String id = div.m124531d().getId();
        if (id != null && this.patch.getPatches().containsKey(id)) {
            return m120326p(div);
        }
        if (div instanceof Div.Container) {
            div = m120317f(((Div.Container) div).getValue(), expressionResolver);
        } else if (div instanceof Div.Grid) {
            div = m120319h(((Div.Grid) div).getValue(), expressionResolver);
        } else if (div instanceof Div.Gallery) {
            div = m120318g(((Div.Gallery) div).getValue(), expressionResolver);
        } else if (div instanceof Div.Pager) {
            div = m120320i(((Div.Pager) div).getValue(), expressionResolver);
        } else if (div instanceof Div.State) {
            div = m120321j(((Div.State) div).getValue(), expressionResolver);
        } else if (div instanceof Div.Tabs) {
            div = m120322k(((Div.Tabs) div).getValue(), expressionResolver);
        }
        return CollectionsKt.m151033e(div);
    }

    /* JADX INFO: renamed from: n */
    private final List m120324n(List divs, ExpressionResolver resolver) {
        ArrayList arrayList = new ArrayList();
        if (divs != null) {
            Iterator it = divs.iterator();
            while (it.hasNext()) {
                arrayList.addAll(m120323l((Div) it.next(), resolver));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private final List m120325o(List states, ExpressionResolver resolver) {
        DivBase divBaseM124531d;
        ArrayList arrayList = new ArrayList();
        Iterator it = states.iterator();
        while (it.hasNext()) {
            DivState.State state = (DivState.State) it.next();
            Div div = state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
            String id = (div == null || (divBaseM124531d = div.m124531d()) == null) ? null : divBaseM124531d.getId();
            if (id != null) {
                List list = (List) this.patch.getPatches().get(id);
                if (list != null && list.size() == 1) {
                    arrayList.add(new DivState.State(state.animationIn, state.animationOut, (Div) list.get(0), state.stateId, state.swipeOutActions));
                    this.appliedPatches.add(id);
                } else if (list == null || !list.isEmpty()) {
                    arrayList.add(m120333x(state, resolver));
                } else {
                    this.appliedPatches.add(id);
                }
            } else {
                arrayList.add(m120333x(state, resolver));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    private final List m120326p(Div div) {
        List list;
        String id = div.m124531d().getId();
        if (id != null && (list = (List) this.patch.getPatches().get(id)) != null) {
            this.appliedPatches.add(id);
            return list;
        }
        return CollectionsKt.m151033e(div);
    }

    /* JADX INFO: renamed from: q */
    private final View m120327q(View currentView, DivBase divWithPatchedChild, String patchedChildId) {
        RecyclerView.Adapter adapter;
        DivPager div;
        List list;
        DivGallery div2;
        List list2;
        int i3 = 0;
        if (currentView instanceof DivRecyclerView) {
            DivRecyclerView divRecyclerView = (DivRecyclerView) currentView;
            if (divRecyclerView.getDiv() == divWithPatchedChild) {
                RecyclerView.Adapter adapter2 = divRecyclerView.getAdapter();
                DivGalleryAdapter divGalleryAdapter = adapter2 instanceof DivGalleryAdapter ? (DivGalleryAdapter) adapter2 : null;
                if (divGalleryAdapter != null && (div2 = divRecyclerView.getDiv()) != null && (list2 = div2.items) != null) {
                    for (Object obj : list2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.m151052x();
                        }
                        if (Intrinsics.m151739e(((Div) obj).m124531d().getId(), patchedChildId)) {
                            divGalleryAdapter.notifyItemChanged(i3);
                            return currentView;
                        }
                        i3 = i4;
                    }
                }
                return currentView;
            }
        } else if (currentView instanceof DivPagerView) {
            DivPagerView divPagerView = (DivPagerView) currentView;
            if (divPagerView.getDiv() == divWithPatchedChild) {
                View childAt = divPagerView.getViewPager().getChildAt(0);
                RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && (div = divPagerView.getDiv()) != null && (list = div.items) != null) {
                    for (Object obj2 : list) {
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.m151052x();
                        }
                        if (Intrinsics.m151739e(((Div) obj2).m124531d().getId(), patchedChildId)) {
                            adapter.notifyItemChanged(i3);
                            return currentView;
                        }
                        i3 = i5;
                    }
                }
                return currentView;
            }
        }
        if (currentView instanceof ViewGroup) {
            Iterator f180295a = ViewGroupKt.m28099b((ViewGroup) currentView).getF180295a();
            while (f180295a.hasNext()) {
                View viewM120327q = m120327q((View) f180295a.next(), divWithPatchedChild, patchedChildId);
                if (viewM120327q != null) {
                    return viewM120327q;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private final Div m120328r(Div currentDiv, List items, Iterator pathIterator, ExpressionResolver resolver, Function1 createPatchedDiv, Function0 patchDiv) {
        if (!pathIterator.hasNext()) {
            return (Div) patchDiv.invoke();
        }
        int iIndexOf = items.indexOf((Div) pathIterator.next());
        if (iIndexOf != -1) {
            List listR1 = CollectionsKt.m151143r1(items);
            listR1.set(iIndexOf, m120329s((Div) listR1.get(iIndexOf), pathIterator, resolver));
            return (Div) createPatchedDiv.invoke(listR1);
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unable to find the next child to patch by following a precalculated path");
        }
        return currentDiv;
    }

    /* JADX INFO: renamed from: s */
    private final Div m120329s(Div currentDiv, Iterator pathIterator, final ExpressionResolver resolver) {
        Div state;
        final DivBase divBaseM124531d = currentDiv.m124531d();
        if (divBaseM124531d instanceof DivContainer) {
            return m120328r(currentDiv, DivCollectionExtensionsKt.m123269k((DivContainer) divBaseM124531d), pathIterator, resolver, new Function1<List<? extends Div>, Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(List it) {
                    Intrinsics.m151744j(it, "it");
                    return new Div.Container(DivContainer.m125147f0((DivContainer) divBaseM124531d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2097153, 8191, null));
                }
            }, new Function0<Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke() {
                    return new DivPatchApply(this.f131981g.patch).m120317f((DivContainer) divBaseM124531d, resolver);
                }
            });
        }
        if (divBaseM124531d instanceof DivGrid) {
            return m120328r(currentDiv, DivCollectionExtensionsKt.m123272n((DivGrid) divBaseM124531d), pathIterator, resolver, new Function1<List<? extends Div>, Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(List it) {
                    Intrinsics.m151744j(it, "it");
                    return new Div.Grid(DivGrid.m126280d0((DivGrid) divBaseM124531d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -524289, 127, null));
                }
            }, new Function0<Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke() {
                    return new DivPatchApply(this.f131985g.patch).m120319h((DivGrid) divBaseM124531d, resolver);
                }
            });
        }
        if (divBaseM124531d instanceof DivGallery) {
            return m120328r(currentDiv, DivCollectionExtensionsKt.m123271m((DivGallery) divBaseM124531d), pathIterator, resolver, new Function1<List<? extends Div>, Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$5
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(List it) {
                    Intrinsics.m151744j(it, "it");
                    return new Div.Gallery(DivGallery.m125949s0((DivGallery) divBaseM124531d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -262145, 511, null));
                }
            }, new Function0<Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke() {
                    return new DivPatchApply(this.f131989g.patch).m120318g((DivGallery) divBaseM124531d, resolver);
                }
            });
        }
        if (divBaseM124531d instanceof DivPager) {
            return m120328r(currentDiv, DivCollectionExtensionsKt.m123273o((DivPager) divBaseM124531d), pathIterator, resolver, new Function1<List<? extends Div>, Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$7
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke(List it) {
                    Intrinsics.m151744j(it, "it");
                    return new Div.Pager(DivPager.m127304e0((DivPager) divBaseM124531d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65537, 127, null));
                }
            }, new Function0<Div>() { // from class: com.yandex.div.core.downloader.DivPatchApply$getPatchedTreeByPath$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Div invoke() {
                    return new DivPatchApply(this.f131993g.patch).m120320i((DivPager) divBaseM124531d, resolver);
                }
            });
        }
        if (divBaseM124531d instanceof DivTabs) {
            if (!pathIterator.hasNext()) {
                return new DivPatchApply(this.patch).m120322k((DivTabs) divBaseM124531d, resolver);
            }
            DivTabs divTabs = (DivTabs) divBaseM124531d;
            List listR1 = CollectionsKt.m151143r1(divTabs.items);
            List list = listR1;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((DivTabs.Item) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String);
            }
            int iIndexOf = arrayList.indexOf(pathIterator.next());
            if (iIndexOf == -1) {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable to find the next child to patch by following a precalculated path");
                }
                return currentDiv;
            }
            DivTabs.Item item = (DivTabs.Item) listR1.get(iIndexOf);
            listR1.set(iIndexOf, new DivTabs.Item(m120329s(item.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, pathIterator, resolver), item.title, item.titleClickAction));
            state = new Div.Tabs(DivTabs.m128577j0(divTabs, null, null, null, null, null, null, null, null, null, null, null, null, null, null, listR1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -16385, 511, null));
        } else {
            if (!(divBaseM124531d instanceof DivState)) {
                return currentDiv;
            }
            if (!pathIterator.hasNext()) {
                return new DivPatchApply(this.patch).m120321j((DivState) divBaseM124531d, resolver);
            }
            DivState divState = (DivState) divBaseM124531d;
            List listR2 = CollectionsKt.m151143r1(divState.states);
            List list2 = listR2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((DivState.State) it2.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String);
            }
            int iIndexOf2 = arrayList2.indexOf(pathIterator.next());
            if (iIndexOf2 == -1) {
                KAssert kAssert2 = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable to find the next child to patch by following a precalculated path");
                }
                return currentDiv;
            }
            DivState.State state2 = (DivState.State) listR2.get(iIndexOf2);
            Div div = state2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
            if (div == null) {
                return currentDiv;
            }
            listR2.set(iIndexOf2, new DivState.State(state2.animationIn, state2.animationOut, m120329s(div, pathIterator, resolver), state2.stateId, state2.swipeOutActions));
            state = new Div.State(DivState.m128385a0(divState, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, listR2, null, null, null, null, null, null, null, null, null, null, null, null, null, -2097153, 7, null));
        }
        return state;
    }

    /* JADX INFO: renamed from: u */
    private final List m120330u(Div currentDiv, String idToFind, ExpressionResolver resolver, List currentPath) {
        DivBase divBaseM124531d;
        currentPath.add(currentDiv);
        DivBase divBaseM124531d2 = currentDiv.m124531d();
        if (divBaseM124531d2 instanceof DivContainer) {
            return m120331v(DivCollectionExtensionsKt.m123269k((DivContainer) divBaseM124531d2), idToFind, resolver, currentPath);
        }
        if (divBaseM124531d2 instanceof DivGrid) {
            return m120331v(DivCollectionExtensionsKt.m123272n((DivGrid) divBaseM124531d2), idToFind, resolver, currentPath);
        }
        if (divBaseM124531d2 instanceof DivGallery) {
            return m120331v(DivCollectionExtensionsKt.m123271m((DivGallery) divBaseM124531d2), idToFind, resolver, currentPath);
        }
        if (divBaseM124531d2 instanceof DivPager) {
            return m120331v(DivCollectionExtensionsKt.m123273o((DivPager) divBaseM124531d2), idToFind, resolver, currentPath);
        }
        if (divBaseM124531d2 instanceof DivTabs) {
            DivTabs divTabs = (DivTabs) divBaseM124531d2;
            List list = divTabs.items;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m151739e(((DivTabs.Item) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String.m124531d().getId(), idToFind)) {
                        return currentPath;
                    }
                }
            }
            Iterator it2 = divTabs.items.iterator();
            while (it2.hasNext()) {
                List listM120330u = m120330u(((DivTabs.Item) it2.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, idToFind, resolver, currentPath);
                if (!listM120330u.isEmpty()) {
                    return listM120330u;
                }
                CollectionsKt.m151071P(currentPath);
            }
            return CollectionsKt.m151042n();
        }
        if (!(divBaseM124531d2 instanceof DivState)) {
            return CollectionsKt.m151042n();
        }
        DivState divState = (DivState) divBaseM124531d2;
        List list2 = divState.states;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Div div = ((DivState.State) it3.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
                if (Intrinsics.m151739e((div == null || (divBaseM124531d = div.m124531d()) == null) ? null : divBaseM124531d.getId(), idToFind)) {
                    return currentPath;
                }
            }
        }
        List list3 = divState.states;
        ArrayList arrayList = new ArrayList();
        Iterator it4 = list3.iterator();
        while (it4.hasNext()) {
            Div div2 = ((DivState.State) it4.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
            if (div2 != null) {
                arrayList.add(div2);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            List listM120330u2 = m120330u((Div) it5.next(), idToFind, resolver, currentPath);
            if (!listM120330u2.isEmpty()) {
                return listM120330u2;
            }
            CollectionsKt.m151071P(currentPath);
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: v */
    private final List m120331v(List list, String str, ExpressionResolver expressionResolver, List list2) {
        List list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m151739e(((Div) it.next()).m124531d().getId(), str)) {
                    return list2;
                }
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            List listM120330u = m120330u((Div) it2.next(), str, expressionResolver, list2);
            if (!listM120330u.isEmpty()) {
                return listM120330u;
            }
            CollectionsKt.m151071P(list2);
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: w */
    static /* synthetic */ List m120332w(DivPatchApply divPatchApply, Div div, String str, ExpressionResolver expressionResolver, List list, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            list = new ArrayList();
        }
        return divPatchApply.m120330u(div, str, expressionResolver, list);
    }

    /* JADX INFO: renamed from: x */
    private final DivState.State m120333x(DivState.State state, ExpressionResolver expressionResolver) {
        Div div = state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
        List listM120323l = div != null ? m120323l(div, expressionResolver) : null;
        return (listM120323l == null || listM120323l.size() != 1) ? state : new DivState.State(state.animationIn, state.animationOut, (Div) listM120323l.get(0), state.stateId, state.swipeOutActions);
    }

    /* JADX INFO: renamed from: m */
    public final List m120334m(Div div, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        return m120323l(div, resolver);
    }

    /* JADX INFO: renamed from: t */
    public final Div m120335t(View parentView, Div parentDiv, String idToPatch, ExpressionResolver resolver) {
        DivBase divBaseM124531d;
        Intrinsics.m151744j(parentView, "parentView");
        Intrinsics.m151744j(parentDiv, "parentDiv");
        Intrinsics.m151744j(idToPatch, "idToPatch");
        Intrinsics.m151744j(resolver, "resolver");
        List listM120332w = m120332w(this, parentDiv, idToPatch, resolver, null, 8, null);
        Iterator it = listM120332w.iterator();
        Object obj = null;
        if (listM120332w.isEmpty()) {
            return null;
        }
        it.next();
        ListIterator listIterator = listM120332w.listIterator(listM120332w.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            Div div = (Div) objPrevious;
            if ((div.m124531d() instanceof DivGallery) || (div.m124531d() instanceof DivPager)) {
                obj = objPrevious;
                break;
            }
        }
        Div div2 = (Div) obj;
        if (div2 != null && (divBaseM124531d = div2.m124531d()) != null) {
            m120327q(parentView, divBaseM124531d, idToPatch);
        }
        return m120329s(parentDiv, it, resolver);
    }
}
