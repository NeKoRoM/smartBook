package com.yandex.div.core.view2.reuse;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.animations.DivComparator;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.reuse.util.RebindTokenUtilsKt;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 L2\u00020\u0001:\u0002MNB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$J\u001f\u0010)\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J-\u0010+\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0019¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00101R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0015038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0015078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0015078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0017078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00109R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00150=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010?R\"\u0010F\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b4\u0010C\"\u0004\bD\u0010ER\u0017\u0010K\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b8\u0010J¨\u0006O"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/RebindTask;", "", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "oldResolver", "newResolver", "Lcom/yandex/div/core/view2/reuse/ComplexRebindReporter;", "reporter", "<init>", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/reuse/ComplexRebindReporter;)V", "Lcom/yandex/div2/DivData;", "oldDivData", "newDivData", "Landroid/view/ViewGroup;", "rootView", "", "a", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Landroid/view/ViewGroup;)Z", "Lcom/yandex/div/core/view2/reuse/ExistingToken;", "existingToken", "Lcom/yandex/div/core/view2/reuse/NewToken;", "newToken", "", "e", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;Lcom/yandex/div/core/view2/reuse/NewToken;)V", "token", "c", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/reuse/NewToken;)V", "Lcom/yandex/div/core/state/DivStatePath;", "path", "i", "(Lcom/yandex/div/core/state/DivStatePath;)Z", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "j", "(Lcom/yandex/div2/Div;Landroid/view/View;)V", "h", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Landroid/view/ViewGroup;Lcom/yandex/div/core/state/DivStatePath;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Lcom/yandex/div/core/view2/Div2View;", "Lcom/yandex/div/core/view2/DivBinder;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lcom/yandex/div/core/view2/reuse/ComplexRebindReporter;", "", "f", "Ljava/util/Set;", "bindingPoints", "", "g", "Ljava/util/List;", "idsToBind", "aloneExisting", "aloneNew", "", "", "Ljava/util/Map;", "aloneIds", CampaignEx.JSON_KEY_AD_K, "Z", "()Z", "setRebindInProgress", "(Z)V", "rebindInProgress", "Lcom/yandex/div/core/view2/reuse/ReusableTokenList;", "l", "Lcom/yandex/div/core/view2/reuse/ReusableTokenList;", "()Lcom/yandex/div/core/view2/reuse/ReusableTokenList;", "reusableList", "m", "Companion", "UnsupportedElementException", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class RebindTask {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View div2View;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivBinder divBinder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ExpressionResolver oldResolver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ExpressionResolver newResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ComplexRebindReporter reporter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Set bindingPoints;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List idsToBind;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List aloneExisting;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List aloneNew;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Map aloneIds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean rebindInProgress;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ReusableTokenList reusableList;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/RebindTask$UnsupportedElementException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", PglCryptUtils.KEY_MESSAGE, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class UnsupportedElementException extends IllegalArgumentException {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String message;

        public UnsupportedElementException(Class type) {
            Intrinsics.m151744j(type, "type");
            this.message = type + " is unsupported by complex rebind";
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    public RebindTask(Div2View div2View, DivBinder divBinder, ExpressionResolver oldResolver, ExpressionResolver newResolver, ComplexRebindReporter reporter) {
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(oldResolver, "oldResolver");
        Intrinsics.m151744j(newResolver, "newResolver");
        Intrinsics.m151744j(reporter, "reporter");
        this.div2View = div2View;
        this.divBinder = divBinder;
        this.oldResolver = oldResolver;
        this.newResolver = newResolver;
        this.reporter = reporter;
        this.bindingPoints = new LinkedHashSet();
        this.idsToBind = new ArrayList();
        this.aloneExisting = new ArrayList();
        this.aloneNew = new ArrayList();
        this.aloneIds = new LinkedHashMap();
        this.reusableList = new ReusableTokenList();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m122523a(DivData oldDivData, DivData newDivData, ViewGroup rootView) {
        Div div;
        Div div2;
        DivData.State stateM121004p0 = this.div2View.m121004p0(oldDivData);
        if (stateM121004p0 == null || (div = stateM121004p0.div) == null) {
            this.reporter.mo122496q();
            return false;
        }
        ExistingToken existingToken = new ExistingToken(DivCollectionExtensionsKt.m123278t(div, this.oldResolver), 0, rootView, null);
        DivData.State stateM121004p1 = this.div2View.m121004p0(newDivData);
        if (stateM121004p1 == null || (div2 = stateM121004p1.div) == null) {
            this.reporter.mo122496q();
            return false;
        }
        NewToken newToken = new NewToken(DivCollectionExtensionsKt.m123278t(div2, this.newResolver), 0, null);
        if (existingToken.getDivHash() == newToken.getDivHash()) {
            m122526e(existingToken, newToken);
        } else {
            m122524c(existingToken);
            m122525d(newToken);
        }
        Iterator it = this.aloneNew.iterator();
        while (it.hasNext()) {
            ExistingToken existingTokenM122521f = ((NewToken) it.next()).getLastExistingParent();
            if (existingTokenM122521f == null) {
                this.reporter.mo122498u();
                return false;
            }
            this.reusableList.m122539g(existingTokenM122521f);
            this.bindingPoints.add(existingTokenM122521f);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private final void m122524c(ExistingToken token) {
        String id = token.getDiv().m124531d().getId();
        if (id != null) {
            this.aloneIds.put(id, token);
        } else {
            this.aloneExisting.add(token);
        }
        Iterator it = ExistingToken.m122502f(token, null, 1, null).iterator();
        while (it.hasNext()) {
            m122524c((ExistingToken) it.next());
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m122525d(NewToken newToken) {
        Object next;
        Iterator it = this.aloneExisting.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ExistingToken) next).getDivHash() != newToken.getDivHash());
        ExistingToken existingToken = (ExistingToken) next;
        if (existingToken != null) {
            this.aloneExisting.remove(existingToken);
            m122526e(existingToken, newToken);
            return;
        }
        String id = newToken.getDiv().m124531d().getId();
        ExistingToken existingToken2 = id != null ? (ExistingToken) this.aloneIds.get(id) : null;
        if (id == null || existingToken2 == null || !Intrinsics.m151739e(existingToken2.getDiv().getClass(), newToken.getDiv().getClass()) || !DivComparator.m121213f(DivComparator.f132722a, existingToken2.getDiv().m124531d(), newToken.getDiv().m124531d(), this.oldResolver, this.newResolver, null, 16, null)) {
            this.aloneNew.add(newToken);
        } else {
            this.aloneIds.remove(id);
            this.idsToBind.add(RebindTokenUtilsKt.m122544a(existingToken2, newToken));
        }
        Iterator it2 = newToken.m122520e().iterator();
        while (it2.hasNext()) {
            m122525d((NewToken) it2.next());
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m122526e(ExistingToken existingToken, NewToken newToken) {
        Object next;
        ExistingToken existingTokenM122544a = RebindTokenUtilsKt.m122544a(existingToken, newToken);
        newToken.m122522h(existingTokenM122544a);
        List listR1 = CollectionsKt.m151143r1(newToken.m122520e());
        ArrayList arrayList = new ArrayList();
        for (ExistingToken existingToken2 : existingToken.m122510e(existingTokenM122544a)) {
            Iterator it = listR1.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((NewToken) next).getDivHash() != existingToken2.getDivHash());
            NewToken newToken2 = (NewToken) next;
            if (newToken2 != null) {
                m122526e(existingToken2, newToken2);
                listR1.remove(newToken2);
            } else {
                arrayList.add(existingToken2);
            }
        }
        if (listR1.size() != arrayList.size()) {
            this.bindingPoints.add(existingTokenM122544a);
        } else {
            this.reusableList.m122533a(existingTokenM122544a);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m122524c((ExistingToken) it2.next());
        }
        Iterator it3 = listR1.iterator();
        while (it3.hasNext()) {
            m122525d((NewToken) it3.next());
        }
    }

    /* JADX INFO: renamed from: i */
    private final boolean m122527i(DivStatePath path) {
        if (this.bindingPoints.isEmpty() && this.reusableList.m122536d()) {
            this.reporter.mo122492l();
            return false;
        }
        for (ExistingToken existingToken : this.aloneExisting) {
            m122528j(existingToken.getDiv(), existingToken.getView());
            this.div2View.m121010y0(existingToken.getView());
        }
        for (ExistingToken existingToken2 : this.aloneIds.values()) {
            m122528j(existingToken2.getDiv(), existingToken2.getView());
            this.div2View.m121010y0(existingToken2.getView());
        }
        for (ExistingToken existingToken3 : this.bindingPoints) {
            if (!CollectionsKt.m151126j0(this.bindingPoints, existingToken3.getParentToken())) {
                BindingContext bindingContextM121346U = BaseDivViewExtensionsKt.m121346U(existingToken3.getView());
                if (bindingContextM121346U == null) {
                    bindingContextM121346U = this.div2View.getBindingContext();
                }
                this.divBinder.m121056b(bindingContextM121346U, existingToken3.getView(), existingToken3.getItem().m123281c(), path);
            }
        }
        for (ExistingToken existingToken4 : this.idsToBind) {
            if (!CollectionsKt.m151126j0(this.bindingPoints, existingToken4.getParentToken())) {
                BindingContext bindingContextM121346U2 = BaseDivViewExtensionsKt.m121346U(existingToken4.getView());
                if (bindingContextM121346U2 == null) {
                    bindingContextM121346U2 = this.div2View.getBindingContext();
                }
                this.divBinder.m121056b(bindingContextM121346U2, existingToken4.getView(), existingToken4.getItem().m123281c(), path);
            }
        }
        m122529b();
        this.reporter.mo122487a();
        return true;
    }

    /* JADX INFO: renamed from: j */
    private final void m122528j(Div div, View view) {
        if (div instanceof Div.Custom ? true : div instanceof Div.Video) {
            this.div2View.getReleaseViewVisitor$div_release().mo122339b(view);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m122529b() {
        this.rebindInProgress = false;
        this.reusableList.m122534b();
        this.bindingPoints.clear();
        this.aloneExisting.clear();
        this.aloneNew.clear();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getRebindInProgress() {
        return this.rebindInProgress;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ReusableTokenList getReusableList() {
        return this.reusableList;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m122532h(DivData oldDivData, DivData newDivData, ViewGroup rootView, DivStatePath path) {
        boolean zM122523a;
        Intrinsics.m151744j(oldDivData, "oldDivData");
        Intrinsics.m151744j(newDivData, "newDivData");
        Intrinsics.m151744j(rootView, "rootView");
        Intrinsics.m151744j(path, "path");
        m122529b();
        this.rebindInProgress = true;
        try {
            zM122523a = m122523a(oldDivData, newDivData, rootView);
        } catch (UnsupportedElementException e3) {
            this.reporter.mo122497r(e3);
            zM122523a = false;
        }
        if (zM122523a) {
            return m122527i(path);
        }
        return false;
    }
}
