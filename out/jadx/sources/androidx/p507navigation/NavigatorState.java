package androidx.p507navigation;

import android.os.Bundle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040#0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010!R*\u0010,\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0-8\u0006¢\u0006\f\n\u0004\b\u0019\u0010.\u001a\u0004\b \u0010/R#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040#0-8\u0006¢\u0006\f\n\u0004\b\u0016\u0010.\u001a\u0004\b$\u0010/¨\u00062"}, m150671d2 = {"Landroidx/navigation/NavigatorState;", "", "<init>", "()V", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/navigation/NavBackStackEntry;)V", "l", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "a", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry;", "popUpTo", "", "saveState", "h", "(Landroidx/navigation/NavBackStackEntry;Z)V", "i", "f", "g", "entry", "e", "j", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "backStackLock", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_backStack", "", "c", "_transitionsInProgress", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", "m", "(Z)V", "isNavigating", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", "transitionsInProgress", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class NavigatorState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ReentrantLock backStackLock = new ReentrantLock(true);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableStateFlow _backStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableStateFlow _transitionsInProgress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isNavigating;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final StateFlow backStack;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final StateFlow transitionsInProgress;

    public NavigatorState() {
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this._backStack = mutableStateFlowM159308a;
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(SetsKt.m151242e());
        this._transitionsInProgress = mutableStateFlowM159308a2;
        this.backStack = FlowKt.m159099c(mutableStateFlowM159308a);
        this.transitionsInProgress = FlowKt.m159099c(mutableStateFlowM159308a2);
    }

    /* JADX INFO: renamed from: a */
    public abstract NavBackStackEntry mo38651a(NavDestination destination, Bundle arguments);

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StateFlow getBackStack() {
        return this.backStack;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final StateFlow getTransitionsInProgress() {
        return this.transitionsInProgress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsNavigating() {
        return this.isNavigating;
    }

    /* JADX INFO: renamed from: e */
    public void mo38652e(NavBackStackEntry entry) {
        Intrinsics.m151744j(entry, "entry");
        MutableStateFlow mutableStateFlow = this._transitionsInProgress;
        mutableStateFlow.setValue(SetsKt.m151248k((Set) mutableStateFlow.getValue(), entry));
    }

    /* JADX INFO: renamed from: f */
    public void m38996f(NavBackStackEntry backStackEntry) {
        int iNextIndex;
        Intrinsics.m151744j(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            List listR1 = CollectionsKt.m151143r1((Collection) this.backStack.getValue());
            ListIterator listIterator = listR1.listIterator(listR1.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (Intrinsics.m151739e(((NavBackStackEntry) listIterator.previous()).getId(), backStackEntry.getId())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            listR1.set(iNextIndex, backStackEntry);
            this._backStack.setValue(listR1);
            Unit unit = Unit.f175455a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m38997g(NavBackStackEntry backStackEntry) {
        Intrinsics.m151744j(backStackEntry, "backStackEntry");
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) listIterator.previous();
            if (Intrinsics.m151739e(navBackStackEntry.getId(), backStackEntry.getId())) {
                MutableStateFlow mutableStateFlow = this._transitionsInProgress;
                mutableStateFlow.setValue(SetsKt.m151250m(SetsKt.m151250m((Set) mutableStateFlow.getValue(), navBackStackEntry), backStackEntry));
                m38996f(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: h */
    public void mo38653h(NavBackStackEntry popUpTo, boolean saveState) {
        Intrinsics.m151744j(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            MutableStateFlow mutableStateFlow = this._backStack;
            Iterable iterable = (Iterable) mutableStateFlow.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (Intrinsics.m151739e((NavBackStackEntry) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            mutableStateFlow.setValue(arrayList);
            Unit unit = Unit.f175455a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo38654i(NavBackStackEntry popUpTo, boolean saveState) {
        Object objPrevious;
        Intrinsics.m151744j(popUpTo, "popUpTo");
        Iterable iterable = (Iterable) this._transitionsInProgress.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((NavBackStackEntry) it.next()) == popUpTo) {
                    Iterable iterable2 = (Iterable) this.backStack.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((NavBackStackEntry) it2.next()) == popUpTo) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        MutableStateFlow mutableStateFlow = this._transitionsInProgress;
        mutableStateFlow.setValue(SetsKt.m151250m((Set) mutableStateFlow.getValue(), popUpTo));
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
            if (!Intrinsics.m151739e(navBackStackEntry, popUpTo) && ((List) this.backStack.getValue()).lastIndexOf(navBackStackEntry) < ((List) this.backStack.getValue()).lastIndexOf(popUpTo)) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry2 != null) {
            MutableStateFlow mutableStateFlow2 = this._transitionsInProgress;
            mutableStateFlow2.setValue(SetsKt.m151250m((Set) mutableStateFlow2.getValue(), navBackStackEntry2));
        }
        mo38653h(popUpTo, saveState);
    }

    /* JADX INFO: renamed from: j */
    public void mo38655j(NavBackStackEntry entry) {
        Intrinsics.m151744j(entry, "entry");
        MutableStateFlow mutableStateFlow = this._transitionsInProgress;
        mutableStateFlow.setValue(SetsKt.m151250m((Set) mutableStateFlow.getValue(), entry));
    }

    /* JADX INFO: renamed from: k */
    public void mo38656k(NavBackStackEntry backStackEntry) {
        Intrinsics.m151744j(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            MutableStateFlow mutableStateFlow = this._backStack;
            mutableStateFlow.setValue(CollectionsKt.m151107U0((Collection) mutableStateFlow.getValue(), backStackEntry));
            Unit unit = Unit.f175455a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m38998l(NavBackStackEntry backStackEntry) {
        Intrinsics.m151744j(backStackEntry, "backStackEntry");
        Iterable iterable = (Iterable) this._transitionsInProgress.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((NavBackStackEntry) it.next()) == backStackEntry) {
                    Iterable iterable2 = (Iterable) this.backStack.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((NavBackStackEntry) it2.next()) == backStackEntry) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151095I0((List) this.backStack.getValue());
        if (navBackStackEntry != null) {
            MutableStateFlow mutableStateFlow = this._transitionsInProgress;
            mutableStateFlow.setValue(SetsKt.m151250m((Set) mutableStateFlow.getValue(), navBackStackEntry));
        }
        MutableStateFlow mutableStateFlow2 = this._transitionsInProgress;
        mutableStateFlow2.setValue(SetsKt.m151250m((Set) mutableStateFlow2.getValue(), backStackEntry));
        mo38656k(backStackEntry);
    }

    /* JADX INFO: renamed from: m */
    public final void m38999m(boolean z2) {
        this.isNavigating = z2;
    }
}
