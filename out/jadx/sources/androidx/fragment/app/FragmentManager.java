package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p509savedstate.SavedStateRegistry;
import androidx.p509savedstate.SavedStateRegistryOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherOwner;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.ActivityResultRegistryOwner;
import androidx.view.result.IntentSenderRequest;
import androidx.view.result.contract.ActivityResultContract;
import androidx.view.result.contract.ActivityResultContracts;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public abstract class FragmentManager implements FragmentResultOwner {

    /* JADX INFO: renamed from: S */
    private static boolean f37717S;

    /* JADX INFO: renamed from: D */
    private ActivityResultLauncher f37721D;

    /* JADX INFO: renamed from: E */
    private ActivityResultLauncher f37722E;

    /* JADX INFO: renamed from: F */
    private ActivityResultLauncher f37723F;

    /* JADX INFO: renamed from: H */
    private boolean f37725H;

    /* JADX INFO: renamed from: I */
    private boolean f37726I;

    /* JADX INFO: renamed from: J */
    private boolean f37727J;

    /* JADX INFO: renamed from: K */
    private boolean f37728K;

    /* JADX INFO: renamed from: L */
    private boolean f37729L;

    /* JADX INFO: renamed from: M */
    private ArrayList f37730M;

    /* JADX INFO: renamed from: N */
    private ArrayList f37731N;

    /* JADX INFO: renamed from: O */
    private ArrayList f37732O;

    /* JADX INFO: renamed from: P */
    private FragmentManagerViewModel f37733P;

    /* JADX INFO: renamed from: Q */
    private FragmentStrictMode.Policy f37734Q;

    /* JADX INFO: renamed from: b */
    private boolean f37737b;

    /* JADX INFO: renamed from: d */
    ArrayList f37739d;

    /* JADX INFO: renamed from: e */
    private ArrayList f37740e;

    /* JADX INFO: renamed from: g */
    private OnBackPressedDispatcher f37742g;

    /* JADX INFO: renamed from: m */
    private ArrayList f37748m;

    /* JADX INFO: renamed from: v */
    private FragmentHostCallback f37757v;

    /* JADX INFO: renamed from: w */
    private FragmentContainer f37758w;

    /* JADX INFO: renamed from: x */
    private Fragment f37759x;

    /* JADX INFO: renamed from: y */
    Fragment f37760y;

    /* JADX INFO: renamed from: a */
    private final ArrayList f37736a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final FragmentStore f37738c = new FragmentStore();

    /* JADX INFO: renamed from: f */
    private final FragmentLayoutInflaterFactory f37741f = new FragmentLayoutInflaterFactory(this);

    /* JADX INFO: renamed from: h */
    private final OnBackPressedCallback f37743h = new OnBackPressedCallback(false) { // from class: androidx.fragment.app.FragmentManager.1
        @Override // androidx.view.OnBackPressedCallback
        /* JADX INFO: renamed from: g */
        public void mo292g() {
            FragmentManager.this.m30972L0();
        }
    };

    /* JADX INFO: renamed from: i */
    private final AtomicInteger f37744i = new AtomicInteger();

    /* JADX INFO: renamed from: j */
    private final Map f37745j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k */
    private final Map f37746k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l */
    private final Map f37747l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n */
    private final FragmentLifecycleCallbacksDispatcher f37749n = new FragmentLifecycleCallbacksDispatcher(this);

    /* JADX INFO: renamed from: o */
    private final CopyOnWriteArrayList f37750o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    private final Consumer f37751p = new Consumer() { // from class: androidx.fragment.app.o
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            this.f38010b.m30905Y0((Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q */
    private final Consumer f37752q = new Consumer() { // from class: androidx.fragment.app.p
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            this.f38011b.m30907Z0((Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r */
    private final Consumer f37753r = new Consumer() { // from class: androidx.fragment.app.q
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            this.f38012b.m30909a1((MultiWindowModeChangedInfo) obj);
        }
    };

    /* JADX INFO: renamed from: s */
    private final Consumer f37754s = new Consumer() { // from class: androidx.fragment.app.r
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            this.f38013b.m30912b1((PictureInPictureModeChangedInfo) obj);
        }
    };

    /* JADX INFO: renamed from: t */
    private final MenuProvider f37755t = new MenuProvider() { // from class: androidx.fragment.app.FragmentManager.2
        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: a */
        public void mo27800a(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.m30957G(menu, menuInflater);
        }

        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: b */
        public void mo27801b(Menu menu) {
            FragmentManager.this.m30978O(menu);
        }

        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: c */
        public void mo27802c(Menu menu) {
            FragmentManager.this.m30983S(menu);
        }

        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: d */
        public boolean mo27803d(MenuItem menuItem) {
            return FragmentManager.this.m30976N(menuItem);
        }
    };

    /* JADX INFO: renamed from: u */
    int f37756u = -1;

    /* JADX INFO: renamed from: z */
    private FragmentFactory f37761z = null;

    /* JADX INFO: renamed from: A */
    private FragmentFactory f37718A = new FragmentFactory() { // from class: androidx.fragment.app.FragmentManager.3
        @Override // androidx.fragment.app.FragmentFactory
        public Fragment instantiate(ClassLoader classLoader, String str) {
            return FragmentManager.this.m30946C0().m30850b(FragmentManager.this.m30946C0().m30869f(), str, null);
        }
    };

    /* JADX INFO: renamed from: B */
    private SpecialEffectsControllerFactory f37719B = null;

    /* JADX INFO: renamed from: C */
    private SpecialEffectsControllerFactory f37720C = new SpecialEffectsControllerFactory() { // from class: androidx.fragment.app.FragmentManager.4
        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        /* JADX INFO: renamed from: a */
        public SpecialEffectsController mo31042a(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    };

    /* JADX INFO: renamed from: G */
    ArrayDeque f37724G = new ArrayDeque();

    /* JADX INFO: renamed from: R */
    private Runnable f37735R = new Runnable() { // from class: androidx.fragment.app.FragmentManager.5
        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m30998e0(true);
        }
    };

    public interface BackStackEntry {
    }

    private class ClearBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: a */
        private final String f37776a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FragmentManager f37777b;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo30757a(ArrayList arrayList, ArrayList arrayList2) {
            return this.f37777b.m31030u(arrayList, arrayList2, this.f37776a);
        }
    }

    static class FragmentIntentSenderContract extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        FragmentIntentSenderContract() {
        }

        @Override // androidx.view.result.contract.ActivityResultContract
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo417a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentM434c = intentSenderRequest.getFillInIntent();
            if (intentM434c != null && (bundleExtra = intentM434c.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentM434c.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentM434c.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.Builder(intentSenderRequest.getIntentSender()).m439b(null).m440c(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).m438a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // androidx.view.result.contract.ActivityResultContract
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult mo418c(int i3, Intent intent) {
            return new ActivityResult(i3, intent);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class FragmentLifecycleCallbacks {
        @Deprecated
        public void onFragmentActivityCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPreAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        public void onFragmentViewDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new Parcelable.Creator<LaunchedFragmentInfo>() { // from class: androidx.fragment.app.FragmentManager.LaunchedFragmentInfo.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i3) {
                return new LaunchedFragmentInfo[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        String f37778b;

        /* JADX INFO: renamed from: c */
        int f37779c;

        LaunchedFragmentInfo(Parcel parcel) {
            this.f37778b = parcel.readString();
            this.f37779c = parcel.readInt();
        }

        LaunchedFragmentInfo(String str, int i3) {
            this.f37778b = str;
            this.f37779c = i3;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeString(this.f37778b);
            parcel.writeInt(this.f37779c);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class LifecycleAwareResultListener implements FragmentResultListener {

        /* JADX INFO: renamed from: a */
        private final Lifecycle f37780a;

        /* JADX INFO: renamed from: b */
        private final FragmentResultListener f37781b;

        /* JADX INFO: renamed from: c */
        private final LifecycleEventObserver f37782c;

        LifecycleAwareResultListener(Lifecycle lifecycle, FragmentResultListener fragmentResultListener, LifecycleEventObserver lifecycleEventObserver) {
            this.f37780a = lifecycle;
            this.f37781b = fragmentResultListener;
            this.f37782c = lifecycleEventObserver;
        }

        @Override // androidx.fragment.app.FragmentResultListener
        /* JADX INFO: renamed from: a */
        public void mo31049a(String str, Bundle bundle) {
            this.f37781b.mo31049a(str, bundle);
        }

        /* JADX INFO: renamed from: b */
        public boolean m31050b(Lifecycle.State state) {
            return this.f37780a.getState().m31339b(state);
        }

        /* JADX INFO: renamed from: c */
        public void m31051c() {
            this.f37780a.mo31330d(this.f37782c);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface OnBackStackChangedListener {
        /* JADX INFO: renamed from: a */
        void mo31052a(Fragment fragment, boolean z2);

        /* JADX INFO: renamed from: b */
        void mo31053b();

        /* JADX INFO: renamed from: c */
        void mo31054c(Fragment fragment, boolean z2);
    }

    interface OpGenerator {
        /* JADX INFO: renamed from: a */
        boolean mo30757a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class PopBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: a */
        final String f37783a;

        /* JADX INFO: renamed from: b */
        final int f37784b;

        /* JADX INFO: renamed from: c */
        final int f37785c;

        PopBackStackState(String str, int i3, int i4) {
            this.f37783a = str;
            this.f37784b = i3;
            this.f37785c = i4;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo30757a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.f37760y;
            if (fragment == null || this.f37784b >= 0 || this.f37783a != null || !fragment.getChildFragmentManager().m31017m1()) {
                return FragmentManager.this.m31023p1(arrayList, arrayList2, this.f37783a, this.f37784b, this.f37785c);
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private class RestoreBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: a */
        private final String f37787a;

        RestoreBackStackState(String str) {
            this.f37787a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo30757a(ArrayList arrayList, ArrayList arrayList2) {
            return FragmentManager.this.m31037x1(arrayList, arrayList2, this.f37787a);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class SaveBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: a */
        private final String f37789a;

        SaveBackStackState(String str) {
            this.f37789a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo30757a(ArrayList arrayList, ArrayList arrayList2) {
            return FragmentManager.this.m30947C1(arrayList, arrayList2, this.f37789a);
        }
    }

    /* JADX INFO: renamed from: J0 */
    static Fragment m30894J0(View view) {
        Object tag = view.getTag(R.id.f37596a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: L1 */
    private void m30895L1(Fragment fragment) {
        ViewGroup viewGroupM30937y0 = m30937y0(fragment);
        if (viewGroupM30937y0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupM30937y0.getTag(R.id.f37598c) == null) {
            viewGroupM30937y0.setTag(R.id.f37598c, fragment);
        }
        ((Fragment) viewGroupM30937y0.getTag(R.id.f37598c)).setPopDirection(fragment.getPopDirection());
    }

    /* JADX INFO: renamed from: N1 */
    private void m30896N1() {
        Iterator it = this.f37738c.m31112k().iterator();
        while (it.hasNext()) {
            m31006i1((FragmentStateManager) it.next());
        }
    }

    /* JADX INFO: renamed from: O1 */
    private void m30897O1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
        FragmentHostCallback fragmentHostCallback = this.f37757v;
        if (fragmentHostCallback != null) {
            try {
                fragmentHostCallback.mo30839h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e3) {
                Log.e("FragmentManager", "Failed dumping state", e3);
                throw runtimeException;
            }
        }
        try {
            m30994a0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e4) {
            Log.e("FragmentManager", "Failed dumping state", e4);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: P */
    private void m30898P(Fragment fragment) {
        if (fragment == null || !fragment.equals(m31008j0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    /* JADX INFO: renamed from: P0 */
    public static boolean m30899P0(int i3) {
        return f37717S || Log.isLoggable("FragmentManager", i3);
    }

    /* JADX INFO: renamed from: Q0 */
    private boolean m30900Q0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m31026r();
    }

    /* JADX INFO: renamed from: Q1 */
    private void m30901Q1() {
        synchronized (this.f37736a) {
            try {
                if (this.f37736a.isEmpty()) {
                    this.f37743h.m298m(m31031u0() > 0 && m30988U0(this.f37759x));
                } else {
                    this.f37743h.m298m(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    private boolean m30902R0() {
        Fragment fragment = this.f37759x;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f37759x.getParentFragmentManager().m30902R0();
    }

    /* JADX INFO: renamed from: W */
    private void m30903W(int i3) {
        try {
            this.f37737b = true;
            this.f37738c.m31105d(i3);
            m31001f1(i3, false);
            Iterator it = m30935x().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).m31205n();
            }
            this.f37737b = false;
            m30998e0(true);
        } catch (Throwable th) {
            this.f37737b = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public /* synthetic */ void m30905Y0(Configuration configuration) {
        if (m30902R0()) {
            m30948D(configuration, false);
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m30906Z() {
        if (this.f37729L) {
            this.f37729L = false;
            m30896N1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public /* synthetic */ void m30907Z0(Integer num) {
        if (m30902R0() && num.intValue() == 80) {
            m30966J(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public /* synthetic */ void m30909a1(MultiWindowModeChangedInfo multiWindowModeChangedInfo) {
        if (m30902R0()) {
            m30968K(multiWindowModeChangedInfo.getIsInMultiWindowMode(), false);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m30911b0() {
        Iterator it = m30935x().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m31205n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public /* synthetic */ void m30912b1(PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo) {
        if (m30902R0()) {
            m30982R(pictureInPictureModeChangedInfo.getIsInPictureInPictureMode(), false);
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m30915d0(boolean z2) {
        if (this.f37737b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f37757v == null) {
            if (!this.f37728K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f37757v.m30870g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2) {
            m30928s();
        }
        if (this.f37730M == null) {
            this.f37730M = new ArrayList();
            this.f37731N = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: g0 */
    private static void m30919g0(ArrayList arrayList, ArrayList arrayList2, int i3, int i4) {
        while (i3 < i4) {
            BackStackRecord backStackRecord = (BackStackRecord) arrayList.get(i3);
            if (((Boolean) arrayList2.get(i3)).booleanValue()) {
                backStackRecord.m30768y(-1);
                backStackRecord.m30752E();
            } else {
                backStackRecord.m30768y(1);
                backStackRecord.m30751D();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m30921h0(ArrayList arrayList, ArrayList arrayList2, int i3, int i4) {
        ArrayList arrayList3;
        boolean z2 = ((BackStackRecord) arrayList.get(i3)).f37875r;
        ArrayList arrayList4 = this.f37732O;
        if (arrayList4 == null) {
            this.f37732O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.f37732O.addAll(this.f37738c.m31116o());
        Fragment fragmentM30958G0 = m30958G0();
        boolean z3 = false;
        for (int i5 = i3; i5 < i4; i5++) {
            BackStackRecord backStackRecord = (BackStackRecord) arrayList.get(i5);
            fragmentM30958G0 = !((Boolean) arrayList2.get(i5)).booleanValue() ? backStackRecord.m30753F(this.f37732O, fragmentM30958G0) : backStackRecord.m30756I(this.f37732O, fragmentM30958G0);
            z3 = z3 || backStackRecord.f37866i;
        }
        this.f37732O.clear();
        if (!z2 && this.f37756u >= 1) {
            for (int i6 = i3; i6 < i4; i6++) {
                Iterator it = ((BackStackRecord) arrayList.get(i6)).f37860c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = ((FragmentTransaction.C2330Op) it.next()).f37878b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f37738c.m31119r(m31039z(fragment));
                    }
                }
            }
        }
        m30919g0(arrayList, arrayList2, i3, i4);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i4 - 1)).booleanValue();
        if (z3 && (arrayList3 = this.f37748m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(m30927r0((BackStackRecord) it2.next()));
            }
            for (OnBackStackChangedListener onBackStackChangedListener : this.f37748m) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    onBackStackChangedListener.mo31052a((Fragment) it3.next(), zBooleanValue);
                }
            }
            for (OnBackStackChangedListener onBackStackChangedListener2 : this.f37748m) {
                Iterator it4 = linkedHashSet.iterator();
                while (it4.hasNext()) {
                    onBackStackChangedListener2.mo31054c((Fragment) it4.next(), zBooleanValue);
                }
            }
        }
        for (int i7 = i3; i7 < i4; i7++) {
            BackStackRecord backStackRecord2 = (BackStackRecord) arrayList.get(i7);
            if (zBooleanValue) {
                for (int size = backStackRecord2.f37860c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((FragmentTransaction.C2330Op) backStackRecord2.f37860c.get(size)).f37878b;
                    if (fragment2 != null) {
                        m31039z(fragment2).m31089m();
                    }
                }
            } else {
                Iterator it5 = backStackRecord2.f37860c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = ((FragmentTransaction.C2330Op) it5.next()).f37878b;
                    if (fragment3 != null) {
                        m31039z(fragment3).m31089m();
                    }
                }
            }
        }
        m31001f1(this.f37756u, true);
        for (SpecialEffectsController specialEffectsController : m30936y(arrayList, i3, i4)) {
            specialEffectsController.m31210v(zBooleanValue);
            specialEffectsController.m31209t();
            specialEffectsController.m31204k();
        }
        while (i3 < i4) {
            BackStackRecord backStackRecord3 = (BackStackRecord) arrayList.get(i3);
            if (((Boolean) arrayList2.get(i3)).booleanValue() && backStackRecord3.f37608v >= 0) {
                backStackRecord3.f37608v = -1;
            }
            backStackRecord3.m30755H();
            i3++;
        }
        if (z3) {
            m30934v1();
        }
    }

    /* JADX INFO: renamed from: k0 */
    private int m30922k0(String str, int i3, boolean z2) {
        ArrayList arrayList = this.f37739d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i3 < 0) {
            if (z2) {
                return 0;
            }
            return this.f37739d.size() - 1;
        }
        int size = this.f37739d.size() - 1;
        while (size >= 0) {
            BackStackRecord backStackRecord = (BackStackRecord) this.f37739d.get(size);
            if ((str != null && str.equals(backStackRecord.m30754G())) || (i3 >= 0 && i3 == backStackRecord.f37608v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z2) {
            if (size == this.f37739d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            BackStackRecord backStackRecord2 = (BackStackRecord) this.f37739d.get(size - 1);
            if ((str == null || !str.equals(backStackRecord2.m30754G())) && (i3 < 0 || i3 != backStackRecord2.f37608v)) {
                return size;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: o0 */
    static FragmentManager m30923o0(View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentM30925p0 = m30925p0(view);
        if (fragmentM30925p0 != null) {
            if (fragmentM30925p0.isAdded()) {
                return fragmentM30925p0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentM30925p0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: renamed from: o1 */
    private boolean m30924o1(String str, int i3, int i4) {
        m30998e0(false);
        m30915d0(true);
        Fragment fragment = this.f37760y;
        if (fragment != null && i3 < 0 && str == null && fragment.getChildFragmentManager().m31017m1()) {
            return true;
        }
        boolean zM31023p1 = m31023p1(this.f37730M, this.f37731N, str, i3, i4);
        if (zM31023p1) {
            this.f37737b = true;
            try {
                m30931t1(this.f37730M, this.f37731N);
                m30930t();
            } catch (Throwable th) {
                m30930t();
                throw th;
            }
        }
        m30901Q1();
        m30906Z();
        this.f37738c.m31103b();
        return zM31023p1;
    }

    /* JADX INFO: renamed from: p0 */
    static Fragment m30925p0(View view) {
        while (view != null) {
            Fragment fragmentM30894J0 = m30894J0(view);
            if (fragmentM30894J0 != null) {
                return fragmentM30894J0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    private void m30926q0() {
        Iterator it = m30935x().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m31206o();
        }
    }

    /* JADX INFO: renamed from: r0 */
    private Set m30927r0(BackStackRecord backStackRecord) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < backStackRecord.f37860c.size(); i3++) {
            Fragment fragment = ((FragmentTransaction.C2330Op) backStackRecord.f37860c.get(i3)).f37878b;
            if (fragment != null && backStackRecord.f37866i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: s */
    private void m30928s() {
        if (m30991W0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: s0 */
    private boolean m30929s0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f37736a) {
            if (this.f37736a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f37736a.size();
                boolean zMo30757a = false;
                for (int i3 = 0; i3 < size; i3++) {
                    zMo30757a |= ((OpGenerator) this.f37736a.get(i3)).mo30757a(arrayList, arrayList2);
                }
                this.f37736a.clear();
                this.f37757v.m30870g().removeCallbacks(this.f37735R);
                return zMo30757a;
            } catch (Throwable th) {
                this.f37736a.clear();
                this.f37757v.m30870g().removeCallbacks(this.f37735R);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m30930t() {
        this.f37737b = false;
        this.f37731N.clear();
        this.f37730M.clear();
    }

    /* JADX INFO: renamed from: t1 */
    private void m30931t1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            if (!((BackStackRecord) arrayList.get(i3)).f37875r) {
                if (i4 != i3) {
                    m30921h0(arrayList, arrayList2, i4, i3);
                }
                i4 = i3 + 1;
                if (((Boolean) arrayList2.get(i3)).booleanValue()) {
                    while (i4 < size && ((Boolean) arrayList2.get(i4)).booleanValue() && !((BackStackRecord) arrayList.get(i4)).f37875r) {
                        i4++;
                    }
                }
                m30921h0(arrayList, arrayList2, i3, i4);
                i3 = i4 - 1;
            }
            i3++;
        }
        if (i4 != size) {
            m30921h0(arrayList, arrayList2, i4, size);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m30932v() {
        boolean zM31067q;
        FragmentHostCallback fragmentHostCallback = this.f37757v;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zM31067q = this.f37738c.m31117p().m31067q();
        } else {
            zM31067q = fragmentHostCallback.m30869f() instanceof Activity ? !((Activity) this.f37757v.m30869f()).isChangingConfigurations() : true;
        }
        if (zM31067q) {
            Iterator it = this.f37745j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f37624b.iterator();
                while (it2.hasNext()) {
                    this.f37738c.m31117p().m31062i((String) it2.next(), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    private FragmentManagerViewModel m30933v0(Fragment fragment) {
        return this.f37733P.m31064l(fragment);
    }

    /* JADX INFO: renamed from: v1 */
    private void m30934v1() {
        if (this.f37748m != null) {
            for (int i3 = 0; i3 < this.f37748m.size(); i3++) {
                ((OnBackStackChangedListener) this.f37748m.get(i3)).mo31053b();
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private Set m30935x() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f37738c.m31112k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((FragmentStateManager) it.next()).m31088k().mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.m31198s(viewGroup, m30961H0()));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: y */
    private Set m30936y(ArrayList arrayList, int i3, int i4) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i3 < i4) {
            Iterator it = ((BackStackRecord) arrayList.get(i3)).f37860c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((FragmentTransaction.C2330Op) it.next()).f37878b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.m31197r(viewGroup, this));
                }
            }
            i3++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: y0 */
    private ViewGroup m30937y0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f37758w.mo30819d()) {
            View viewMo30818c = this.f37758w.mo30818c(fragment.mContainerId);
            if (viewMo30818c instanceof ViewGroup) {
                return (ViewGroup) viewMo30818c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z1 */
    static int m30938z1(int i3) {
        if (i3 == 4097) {
            return 8194;
        }
        if (i3 == 8194) {
            return 4097;
        }
        if (i3 == 8197) {
            return IronSourceConstants.NT_DESTROY;
        }
        if (i3 != 4099) {
            return i3 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    /* JADX INFO: renamed from: A */
    void m30939A(Fragment fragment) {
        if (m30899P0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (m30899P0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f37738c.m31122u(fragment);
            if (m30900Q0(fragment)) {
                this.f37725H = true;
            }
            m30895L1(fragment);
        }
    }

    /* JADX INFO: renamed from: A0 */
    FragmentStore m30940A0() {
        return this.f37738c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public Bundle m30904X0() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        m30926q0();
        m30911b0();
        m30998e0(true);
        this.f37726I = true;
        this.f37733P.m31069s(true);
        ArrayList arrayListM31126y = this.f37738c.m31126y();
        HashMap mapM31114m = this.f37738c.m31114m();
        if (!mapM31114m.isEmpty()) {
            ArrayList arrayListM31127z = this.f37738c.m31127z();
            ArrayList arrayList = this.f37739d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i3 = 0; i3 < size; i3++) {
                    backStackRecordStateArr[i3] = new BackStackRecordState((BackStackRecord) this.f37739d.get(i3));
                    if (m30899P0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i3 + ": " + this.f37739d.get(i3));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f37791b = arrayListM31126y;
            fragmentManagerState.f37792c = arrayListM31127z;
            fragmentManagerState.f37793d = backStackRecordStateArr;
            fragmentManagerState.f37794f = this.f37744i.get();
            Fragment fragment = this.f37760y;
            if (fragment != null) {
                fragmentManagerState.f37795g = fragment.mWho;
            }
            fragmentManagerState.f37796h.addAll(this.f37745j.keySet());
            fragmentManagerState.f37797i.addAll(this.f37745j.values());
            fragmentManagerState.f37798j = new ArrayList(this.f37724G);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f37746k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f37746k.get(str));
            }
            for (String str2 : mapM31114m.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM31114m.get(str2));
            }
        } else if (m30899P0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    /* JADX INFO: renamed from: B */
    void m30942B() {
        this.f37726I = false;
        this.f37727J = false;
        this.f37733P.m31069s(false);
        m30903W(4);
    }

    /* JADX INFO: renamed from: B0 */
    public List m30943B0() {
        return this.f37738c.m31116o();
    }

    /* JADX INFO: renamed from: B1 */
    public void m30944B1(String str) {
        m30995c0(new SaveBackStackState(str), false);
    }

    /* JADX INFO: renamed from: C */
    void m30945C() {
        this.f37726I = false;
        this.f37727J = false;
        this.f37733P.m31069s(false);
        m30903W(0);
    }

    /* JADX INFO: renamed from: C0 */
    public FragmentHostCallback m30946C0() {
        return this.f37757v;
    }

    /* JADX INFO: renamed from: C1 */
    boolean m30947C1(ArrayList arrayList, ArrayList arrayList2, String str) {
        int i3;
        int iM30922k0 = m30922k0(str, -1, true);
        if (iM30922k0 < 0) {
            return false;
        }
        for (int i4 = iM30922k0; i4 < this.f37739d.size(); i4++) {
            BackStackRecord backStackRecord = (BackStackRecord) this.f37739d.get(i4);
            if (!backStackRecord.f37875r) {
                m30897O1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + backStackRecord + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i5 = iM30922k0; i5 < this.f37739d.size(); i5++) {
            BackStackRecord backStackRecord2 = (BackStackRecord) this.f37739d.get(i5);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (FragmentTransaction.C2330Op c2330Op : backStackRecord2.f37860c) {
                Fragment fragment = c2330Op.f37878b;
                if (fragment != null) {
                    if (!c2330Op.f37879c || (i3 = c2330Op.f37877a) == 1 || i3 == 2 || i3 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i6 = c2330Op.f37877a;
                    if (i6 == 1 || i6 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("saveBackStack(\"");
                sb.append(str);
                sb.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb.append(" in ");
                sb.append(backStackRecord2);
                sb.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                m30897O1(new IllegalArgumentException(sb.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must not contain retained fragments. Found ");
                sb2.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb2.append("fragment ");
                sb2.append(fragment2);
                m30897O1(new IllegalArgumentException(sb2.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.m31029t0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Fragment) it.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.f37739d.size() - iM30922k0);
        for (int i7 = iM30922k0; i7 < this.f37739d.size(); i7++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.f37739d.size() - 1; size >= iM30922k0; size--) {
            BackStackRecord backStackRecord3 = (BackStackRecord) this.f37739d.remove(size);
            BackStackRecord backStackRecord4 = new BackStackRecord(backStackRecord3);
            backStackRecord4.m30769z();
            arrayList4.set(size - iM30922k0, new BackStackRecordState(backStackRecord4));
            backStackRecord3.f37609w = true;
            arrayList.add(backStackRecord3);
            arrayList2.add(Boolean.TRUE);
        }
        this.f37745j.put(str, backStackState);
        return true;
    }

    /* JADX INFO: renamed from: D */
    void m30948D(Configuration configuration, boolean z2) {
        if (z2 && (this.f37757v instanceof OnConfigurationChangedProvider)) {
            m30897O1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z2) {
                    fragment.mChildFragmentManager.m30948D(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    LayoutInflater.Factory2 m30949D0() {
        return this.f37741f;
    }

    /* JADX INFO: renamed from: D1 */
    public Fragment.SavedState m30950D1(Fragment fragment) {
        FragmentStateManager fragmentStateManagerM31115n = this.f37738c.m31115n(fragment.mWho);
        if (fragmentStateManagerM31115n == null || !fragmentStateManagerM31115n.m31088k().equals(fragment)) {
            m30897O1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return fragmentStateManagerM31115n.m31093q();
    }

    /* JADX INFO: renamed from: E */
    boolean m30951E(MenuItem menuItem) {
        if (this.f37756u < 1) {
            return false;
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E0 */
    FragmentLifecycleCallbacksDispatcher m30952E0() {
        return this.f37749n;
    }

    /* JADX INFO: renamed from: E1 */
    void m30953E1() {
        synchronized (this.f37736a) {
            try {
                if (this.f37736a.size() == 1) {
                    this.f37757v.m30870g().removeCallbacks(this.f37735R);
                    this.f37757v.m30870g().post(this.f37735R);
                    m30901Q1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    void m30954F() {
        this.f37726I = false;
        this.f37727J = false;
        this.f37733P.m31069s(false);
        m30903W(1);
    }

    /* JADX INFO: renamed from: F0 */
    Fragment m30955F0() {
        return this.f37759x;
    }

    /* JADX INFO: renamed from: F1 */
    void m30956F1(Fragment fragment, boolean z2) {
        ViewGroup viewGroupM30937y0 = m30937y0(fragment);
        if (viewGroupM30937y0 == null || !(viewGroupM30937y0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM30937y0).setDrawDisappearingViewsLast(!z2);
    }

    /* JADX INFO: renamed from: G */
    boolean m30957G(Menu menu, MenuInflater menuInflater) {
        if (this.f37756u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null && m30986T0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z2 = true;
            }
        }
        if (this.f37740e != null) {
            for (int i3 = 0; i3 < this.f37740e.size(); i3++) {
                Fragment fragment2 = (Fragment) this.f37740e.get(i3);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f37740e = arrayList;
        return z2;
    }

    /* JADX INFO: renamed from: G0 */
    public Fragment m30958G0() {
        return this.f37760y;
    }

    /* JADX INFO: renamed from: G1 */
    public void m30959G1(FragmentFactory fragmentFactory) {
        this.f37761z = fragmentFactory;
    }

    /* JADX INFO: renamed from: H */
    void m30960H() {
        this.f37728K = true;
        m30998e0(true);
        m30911b0();
        m30932v();
        m30903W(-1);
        Object obj = this.f37757v;
        if (obj instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj).removeOnTrimMemoryListener(this.f37752q);
        }
        Object obj2 = this.f37757v;
        if (obj2 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj2).removeOnConfigurationChangedListener(this.f37751p);
        }
        Object obj3 = this.f37757v;
        if (obj3 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj3).removeOnMultiWindowModeChangedListener(this.f37753r);
        }
        Object obj4 = this.f37757v;
        if (obj4 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj4).removeOnPictureInPictureModeChangedListener(this.f37754s);
        }
        Object obj5 = this.f37757v;
        if ((obj5 instanceof MenuHost) && this.f37759x == null) {
            ((MenuHost) obj5).removeMenuProvider(this.f37755t);
        }
        this.f37757v = null;
        this.f37758w = null;
        this.f37759x = null;
        if (this.f37742g != null) {
            this.f37743h.m296k();
            this.f37742g = null;
        }
        ActivityResultLauncher activityResultLauncher = this.f37721D;
        if (activityResultLauncher != null) {
            activityResultLauncher.mo373c();
            this.f37722E.mo373c();
            this.f37723F.mo373c();
        }
    }

    /* JADX INFO: renamed from: H0 */
    SpecialEffectsControllerFactory m30961H0() {
        SpecialEffectsControllerFactory specialEffectsControllerFactory = this.f37719B;
        if (specialEffectsControllerFactory != null) {
            return specialEffectsControllerFactory;
        }
        Fragment fragment = this.f37759x;
        return fragment != null ? fragment.mFragmentManager.m30961H0() : this.f37720C;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m30962H1(String str, Bundle bundle) {
        LifecycleAwareResultListener lifecycleAwareResultListener = (LifecycleAwareResultListener) this.f37747l.get(str);
        if (lifecycleAwareResultListener == null || !lifecycleAwareResultListener.m31050b(Lifecycle.State.STARTED)) {
            this.f37746k.put(str, bundle);
        } else {
            lifecycleAwareResultListener.mo31049a(str, bundle);
        }
        if (m30899P0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    /* JADX INFO: renamed from: I */
    void m30963I() {
        m30903W(1);
    }

    /* JADX INFO: renamed from: I0 */
    public FragmentStrictMode.Policy m30964I0() {
        return this.f37734Q;
    }

    /* JADX INFO: renamed from: I1 */
    public final void m30965I1(final String str, LifecycleOwner lifecycleOwner, final FragmentResultListener fragmentResultListener) {
        final Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.fragment.app.FragmentManager.6
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                Bundle bundle;
                if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) FragmentManager.this.f37746k.get(str)) != null) {
                    fragmentResultListener.mo31049a(str, bundle);
                    FragmentManager.this.m31033w(str);
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycle.mo31330d(this);
                    FragmentManager.this.f37747l.remove(str);
                }
            }
        };
        LifecycleAwareResultListener lifecycleAwareResultListener = (LifecycleAwareResultListener) this.f37747l.put(str, new LifecycleAwareResultListener(lifecycle, fragmentResultListener, lifecycleEventObserver));
        if (lifecycleAwareResultListener != null) {
            lifecycleAwareResultListener.m31051c();
        }
        if (m30899P0(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + fragmentResultListener);
        }
        lifecycle.mo31327a(lifecycleEventObserver);
    }

    /* JADX INFO: renamed from: J */
    void m30966J(boolean z2) {
        if (z2 && (this.f37757v instanceof OnTrimMemoryProvider)) {
            m30897O1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z2) {
                    fragment.mChildFragmentManager.m30966J(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: J1 */
    void m30967J1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(m31008j0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: K */
    void m30968K(boolean z2, boolean z3) {
        if (z3 && (this.f37757v instanceof OnMultiWindowModeChangedProvider)) {
            m30897O1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z2);
                if (z3) {
                    fragment.mChildFragmentManager.m30968K(z2, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    ViewModelStore m30969K0(Fragment fragment) {
        return this.f37733P.m31066p(fragment);
    }

    /* JADX INFO: renamed from: K1 */
    void m30970K1(Fragment fragment) {
        if (fragment == null || (fragment.equals(m31008j0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f37760y;
            this.f37760y = fragment;
            m30898P(fragment2);
            m30898P(this.f37760y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: L */
    void m30971L(Fragment fragment) {
        Iterator it = this.f37750o.iterator();
        while (it.hasNext()) {
            ((FragmentOnAttachListener) it.next()).mo30838a(this, fragment);
        }
    }

    /* JADX INFO: renamed from: L0 */
    void m30972L0() {
        m30998e0(true);
        if (this.f37743h.getIsEnabled()) {
            m31017m1();
        } else {
            this.f37742g.m318o();
        }
    }

    /* JADX INFO: renamed from: M */
    void m30973M() {
        for (Fragment fragment : this.f37738c.m31113l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.m30973M();
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    void m30974M0(Fragment fragment) {
        if (m30899P0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        m30895L1(fragment);
    }

    /* JADX INFO: renamed from: M1 */
    void m30975M1(Fragment fragment) {
        if (m30899P0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* JADX INFO: renamed from: N */
    boolean m30976N(MenuItem menuItem) {
        if (this.f37756u < 1) {
            return false;
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    void m30977N0(Fragment fragment) {
        if (fragment.mAdded && m30900Q0(fragment)) {
            this.f37725H = true;
        }
    }

    /* JADX INFO: renamed from: O */
    void m30978O(Menu menu) {
        if (this.f37756u < 1) {
            return;
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m30979O0() {
        return this.f37728K;
    }

    /* JADX INFO: renamed from: P1 */
    public void m30980P1(FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        this.f37749n.m30893p(fragmentLifecycleCallbacks);
    }

    /* JADX INFO: renamed from: Q */
    void m30981Q() {
        m30903W(5);
    }

    /* JADX INFO: renamed from: R */
    void m30982R(boolean z2, boolean z3) {
        if (z3 && (this.f37757v instanceof OnPictureInPictureModeChangedProvider)) {
            m30897O1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z2);
                if (z3) {
                    fragment.mChildFragmentManager.m30982R(z2, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    boolean m30983S(Menu menu) {
        boolean z2 = false;
        if (this.f37756u < 1) {
            return false;
        }
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null && m30986T0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: S0 */
    boolean m30984S0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* JADX INFO: renamed from: T */
    void m30985T() {
        m30901Q1();
        m30898P(this.f37760y);
    }

    /* JADX INFO: renamed from: T0 */
    boolean m30986T0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    /* JADX INFO: renamed from: U */
    void m30987U() {
        this.f37726I = false;
        this.f37727J = false;
        this.f37733P.m31069s(false);
        m30903W(7);
    }

    /* JADX INFO: renamed from: U0 */
    boolean m30988U0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.m30958G0()) && m30988U0(fragmentManager.f37759x);
    }

    /* JADX INFO: renamed from: V */
    void m30989V() {
        this.f37726I = false;
        this.f37727J = false;
        this.f37733P.m31069s(false);
        m30903W(5);
    }

    /* JADX INFO: renamed from: V0 */
    boolean m30990V0(int i3) {
        return this.f37756u >= i3;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m30991W0() {
        return this.f37726I || this.f37727J;
    }

    /* JADX INFO: renamed from: X */
    void m30992X() {
        this.f37727J = true;
        this.f37733P.m31069s(true);
        m30903W(4);
    }

    /* JADX INFO: renamed from: Y */
    void m30993Y() {
        m30903W(2);
    }

    /* JADX INFO: renamed from: a0 */
    public void m30994a0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f37738c.m31106e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f37740e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                Fragment fragment = (Fragment) this.f37740e.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f37739d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                BackStackRecord backStackRecord = (BackStackRecord) this.f37739d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.m30749B(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f37744i.get());
        synchronized (this.f37736a) {
            try {
                int size3 = this.f37736a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size3; i5++) {
                        OpGenerator opGenerator = (OpGenerator) this.f37736a.get(i5);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println(opGenerator);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f37757v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f37758w);
        if (this.f37759x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f37759x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f37756u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f37726I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f37727J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f37728K);
        if (this.f37725H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f37725H);
        }
    }

    /* JADX INFO: renamed from: c0 */
    void m30995c0(OpGenerator opGenerator, boolean z2) {
        if (!z2) {
            if (this.f37757v == null) {
                if (!this.f37728K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m30928s();
        }
        synchronized (this.f37736a) {
            try {
                if (this.f37757v == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f37736a.add(opGenerator);
                    m30953E1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    void m30996c1(Fragment fragment, String[] strArr, int i3) {
        if (this.f37723F == null) {
            this.f37757v.m30871k(fragment, strArr, i3);
            return;
        }
        this.f37724G.addLast(new LaunchedFragmentInfo(fragment.mWho, i3));
        this.f37723F.m420a(strArr);
    }

    /* JADX INFO: renamed from: d1 */
    void m30997d1(Fragment fragment, Intent intent, int i3, Bundle bundle) {
        if (this.f37721D == null) {
            this.f37757v.m30872m(fragment, intent, i3, bundle);
            return;
        }
        this.f37724G.addLast(new LaunchedFragmentInfo(fragment.mWho, i3));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f37721D.m420a(intent);
    }

    /* JADX INFO: renamed from: e0 */
    boolean m30998e0(boolean z2) {
        m30915d0(z2);
        boolean z3 = false;
        while (m30929s0(this.f37730M, this.f37731N)) {
            z3 = true;
            this.f37737b = true;
            try {
                m30931t1(this.f37730M, this.f37731N);
                m30930t();
            } catch (Throwable th) {
                m30930t();
                throw th;
            }
        }
        m30901Q1();
        m30906Z();
        this.f37738c.m31103b();
        return z3;
    }

    /* JADX INFO: renamed from: e1 */
    void m30999e1(Fragment fragment, IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) {
        Intent intent2;
        if (this.f37722E == null) {
            this.f37757v.m30873n(fragment, intentSender, i3, intent, i4, i5, i6, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (m30899P0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        IntentSenderRequest intentSenderRequestM438a = new IntentSenderRequest.Builder(intentSender).m439b(intent2).m440c(i5, i4).m438a();
        this.f37724G.addLast(new LaunchedFragmentInfo(fragment.mWho, i3));
        if (m30899P0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f37722E.m420a(intentSenderRequestM438a);
    }

    /* JADX INFO: renamed from: f0 */
    void m31000f0(OpGenerator opGenerator, boolean z2) {
        if (z2 && (this.f37757v == null || this.f37728K)) {
            return;
        }
        m30915d0(z2);
        if (opGenerator.mo30757a(this.f37730M, this.f37731N)) {
            this.f37737b = true;
            try {
                m30931t1(this.f37730M, this.f37731N);
                m30930t();
            } catch (Throwable th) {
                m30930t();
                throw th;
            }
        }
        m30901Q1();
        m30906Z();
        this.f37738c.m31103b();
    }

    /* JADX INFO: renamed from: f1 */
    void m31001f1(int i3, boolean z2) {
        FragmentHostCallback fragmentHostCallback;
        if (this.f37757v == null && i3 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i3 != this.f37756u) {
            this.f37756u = i3;
            this.f37738c.m31121t();
            m30896N1();
            if (this.f37725H && (fragmentHostCallback = this.f37757v) != null && this.f37756u == 7) {
                fragmentHostCallback.mo30843o();
                this.f37725H = false;
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    void m31002g1() {
        if (this.f37757v == null) {
            return;
        }
        this.f37726I = false;
        this.f37727J = false;
        this.f37733P.m31069s(false);
        for (Fragment fragment : this.f37738c.m31116o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: renamed from: h1 */
    void m31003h1(FragmentContainerView fragmentContainerView) {
        View view;
        for (FragmentStateManager fragmentStateManager : this.f37738c.m31112k()) {
            Fragment fragmentM31088k = fragmentStateManager.m31088k();
            if (fragmentM31088k.mContainerId == fragmentContainerView.getId() && (view = fragmentM31088k.mView) != null && view.getParent() == null) {
                fragmentM31088k.mContainer = fragmentContainerView;
                fragmentStateManager.m31079b();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    void m31004i(BackStackRecord backStackRecord) {
        if (this.f37739d == null) {
            this.f37739d = new ArrayList();
        }
        this.f37739d.add(backStackRecord);
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m31005i0() {
        boolean zM30998e0 = m30998e0(true);
        m30926q0();
        return zM30998e0;
    }

    /* JADX INFO: renamed from: i1 */
    void m31006i1(FragmentStateManager fragmentStateManager) {
        Fragment fragmentM31088k = fragmentStateManager.m31088k();
        if (fragmentM31088k.mDeferStart) {
            if (this.f37737b) {
                this.f37729L = true;
            } else {
                fragmentM31088k.mDeferStart = false;
                fragmentStateManager.m31089m();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    FragmentStateManager m31007j(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.m31240h(fragment, str);
        }
        if (m30899P0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        FragmentStateManager fragmentStateManagerM31039z = m31039z(fragment);
        fragment.mFragmentManager = this;
        this.f37738c.m31119r(fragmentStateManagerM31039z);
        if (!fragment.mDetached) {
            this.f37738c.m31102a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m30900Q0(fragment)) {
                this.f37725H = true;
            }
        }
        return fragmentStateManagerM31039z;
    }

    /* JADX INFO: renamed from: j0 */
    Fragment m31008j0(String str) {
        return this.f37738c.m31107f(str);
    }

    /* JADX INFO: renamed from: j1 */
    public void m31009j1() {
        m30995c0(new PopBackStackState(null, -1, 0), false);
    }

    /* JADX INFO: renamed from: k */
    public void m31010k(FragmentOnAttachListener fragmentOnAttachListener) {
        this.f37750o.add(fragmentOnAttachListener);
    }

    /* JADX INFO: renamed from: k1 */
    void m31011k1(int i3, int i4, boolean z2) {
        if (i3 >= 0) {
            m30995c0(new PopBackStackState(null, i3, i4), z2);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i3);
    }

    /* JADX INFO: renamed from: l */
    public void m31012l(OnBackStackChangedListener onBackStackChangedListener) {
        if (this.f37748m == null) {
            this.f37748m = new ArrayList();
        }
        this.f37748m.add(onBackStackChangedListener);
    }

    /* JADX INFO: renamed from: l0 */
    public Fragment m31013l0(int i3) {
        return this.f37738c.m31108g(i3);
    }

    /* JADX INFO: renamed from: l1 */
    public void m31014l1(String str, int i3) {
        m30995c0(new PopBackStackState(str, -1, i3), false);
    }

    /* JADX INFO: renamed from: m */
    void m31015m(Fragment fragment) {
        this.f37733P.m31060g(fragment);
    }

    /* JADX INFO: renamed from: m0 */
    public Fragment m31016m0(String str) {
        return this.f37738c.m31109h(str);
    }

    /* JADX INFO: renamed from: m1 */
    public boolean m31017m1() {
        return m30924o1(null, -1, 0);
    }

    /* JADX INFO: renamed from: n */
    int m31018n() {
        return this.f37744i.getAndIncrement();
    }

    /* JADX INFO: renamed from: n0 */
    Fragment m31019n0(String str) {
        return this.f37738c.m31110i(str);
    }

    /* JADX INFO: renamed from: n1 */
    public boolean m31020n1(int i3, int i4) {
        if (i3 >= 0) {
            return m30924o1(null, i3, i4);
        }
        throw new IllegalArgumentException("Bad id: " + i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    void m31021o(FragmentHostCallback fragmentHostCallback, FragmentContainer fragmentContainer, final Fragment fragment) {
        String str;
        if (this.f37757v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f37757v = fragmentHostCallback;
        this.f37758w = fragmentContainer;
        this.f37759x = fragment;
        if (fragment != null) {
            m31010k(new FragmentOnAttachListener() { // from class: androidx.fragment.app.FragmentManager.7
                @Override // androidx.fragment.app.FragmentOnAttachListener
                /* JADX INFO: renamed from: a */
                public void mo30838a(FragmentManager fragmentManager, Fragment fragment2) {
                    fragment.onAttachFragment(fragment2);
                }
            });
        } else if (fragmentHostCallback instanceof FragmentOnAttachListener) {
            m31010k((FragmentOnAttachListener) fragmentHostCallback);
        }
        if (this.f37759x != null) {
            m30901Q1();
        }
        if (fragmentHostCallback instanceof OnBackPressedDispatcherOwner) {
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) fragmentHostCallback;
            OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
            this.f37742g = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcher.m313i(lifecycleOwner, this.f37743h);
        }
        if (fragment != null) {
            this.f37733P = fragment.mFragmentManager.m30933v0(fragment);
        } else if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            this.f37733P = FragmentManagerViewModel.m31058n(((ViewModelStoreOwner) fragmentHostCallback).getViewModelStore());
        } else {
            this.f37733P = new FragmentManagerViewModel(false);
        }
        this.f37733P.m31069s(m30991W0());
        this.f37738c.m31100A(this.f37733P);
        Object obj = this.f37757v;
        if ((obj instanceof SavedStateRegistryOwner) && fragment == null) {
            SavedStateRegistry savedStateRegistry = ((SavedStateRegistryOwner) obj).getSavedStateRegistry();
            savedStateRegistry.m40656h("android:support:fragments", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.fragment.app.s
                @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
                /* JADX INFO: renamed from: d */
                public final Bundle mo354d() {
                    return this.f38014a.m30904X0();
                }
            });
            Bundle bundleM40651b = savedStateRegistry.m40651b("android:support:fragments");
            if (bundleM40651b != null) {
                m31038y1(bundleM40651b);
            }
        }
        Object obj2 = this.f37757v;
        if (obj2 instanceof ActivityResultRegistryOwner) {
            ActivityResultRegistry activityResultRegistry = ((ActivityResultRegistryOwner) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + StringUtils.PROCESS_POSTFIX_DELIMITER;
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f37721D = activityResultRegistry.m429i(str2 + "StartActivityForResult", new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.8
                @Override // androidx.view.result.ActivityResultCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onActivityResult(ActivityResult activityResult) {
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f37724G.pollLast();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No Activities were started for result for " + this);
                        return;
                    }
                    String str3 = launchedFragmentInfo.f37778b;
                    int i3 = launchedFragmentInfo.f37779c;
                    Fragment fragmentM31110i = FragmentManager.this.f37738c.m31110i(str3);
                    if (fragmentM31110i != null) {
                        fragmentM31110i.onActivityResult(i3, activityResult.m410d(), activityResult.m409c());
                        return;
                    }
                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                }
            });
            this.f37722E = activityResultRegistry.m429i(str2 + "StartIntentSenderForResult", new FragmentIntentSenderContract(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.9
                @Override // androidx.view.result.ActivityResultCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onActivityResult(ActivityResult activityResult) {
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f37724G.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No IntentSenders were started for " + this);
                        return;
                    }
                    String str3 = launchedFragmentInfo.f37778b;
                    int i3 = launchedFragmentInfo.f37779c;
                    Fragment fragmentM31110i = FragmentManager.this.f37738c.m31110i(str3);
                    if (fragmentM31110i != null) {
                        fragmentM31110i.onActivityResult(i3, activityResult.m410d(), activityResult.m409c());
                        return;
                    }
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                }
            });
            this.f37723F = activityResultRegistry.m429i(str2 + "RequestPermissions", new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback<Map<String, Boolean>>() { // from class: androidx.fragment.app.FragmentManager.10
                @Override // androidx.view.result.ActivityResultCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onActivityResult(Map map) {
                    String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                    ArrayList arrayList = new ArrayList(map.values());
                    int[] iArr = new int[arrayList.size()];
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        iArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue() ? 0 : -1;
                    }
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f37724G.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No permissions were requested for " + this);
                        return;
                    }
                    String str3 = launchedFragmentInfo.f37778b;
                    int i4 = launchedFragmentInfo.f37779c;
                    Fragment fragmentM31110i = FragmentManager.this.f37738c.m31110i(str3);
                    if (fragmentM31110i != null) {
                        fragmentM31110i.onRequestPermissionsResult(i4, strArr, iArr);
                        return;
                    }
                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str3);
                }
            });
        }
        Object obj3 = this.f37757v;
        if (obj3 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj3).addOnConfigurationChangedListener(this.f37751p);
        }
        Object obj4 = this.f37757v;
        if (obj4 instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj4).addOnTrimMemoryListener(this.f37752q);
        }
        Object obj5 = this.f37757v;
        if (obj5 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj5).addOnMultiWindowModeChangedListener(this.f37753r);
        }
        Object obj6 = this.f37757v;
        if (obj6 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj6).addOnPictureInPictureModeChangedListener(this.f37754s);
        }
        Object obj7 = this.f37757v;
        if ((obj7 instanceof MenuHost) && fragment == null) {
            ((MenuHost) obj7).addMenuProvider(this.f37755t);
        }
    }

    /* JADX INFO: renamed from: p */
    void m31022p(Fragment fragment) {
        if (m30899P0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f37738c.m31102a(fragment);
            if (m30899P0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m30900Q0(fragment)) {
                this.f37725H = true;
            }
        }
    }

    /* JADX INFO: renamed from: p1 */
    boolean m31023p1(ArrayList arrayList, ArrayList arrayList2, String str, int i3, int i4) {
        int iM30922k0 = m30922k0(str, i3, (i4 & 1) != 0);
        if (iM30922k0 < 0) {
            return false;
        }
        for (int size = this.f37739d.size() - 1; size >= iM30922k0; size--) {
            arrayList.add((BackStackRecord) this.f37739d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public FragmentTransaction m31024q() {
        return new BackStackRecord(this);
    }

    /* JADX INFO: renamed from: q1 */
    public void m31025q1(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m30897O1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* JADX INFO: renamed from: r */
    boolean m31026r() {
        boolean zM30900Q0 = false;
        for (Fragment fragment : this.f37738c.m31113l()) {
            if (fragment != null) {
                zM30900Q0 = m30900Q0(fragment);
            }
            if (zM30900Q0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r1 */
    public void m31027r1(FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z2) {
        this.f37749n.m30892o(fragmentLifecycleCallbacks, z2);
    }

    /* JADX INFO: renamed from: s1 */
    void m31028s1(Fragment fragment) {
        if (m30899P0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f37738c.m31122u(fragment);
        if (m30900Q0(fragment)) {
            this.f37725H = true;
        }
        fragment.mRemoving = true;
        m30895L1(fragment);
    }

    /* JADX INFO: renamed from: t0 */
    List m31029t0() {
        return this.f37738c.m31113l();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f37759x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f37759x)));
            sb.append("}");
        } else {
            FragmentHostCallback fragmentHostCallback = this.f37757v;
            if (fragmentHostCallback != null) {
                sb.append(fragmentHostCallback.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f37757v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    boolean m31030u(ArrayList arrayList, ArrayList arrayList2, String str) {
        if (m31037x1(arrayList, arrayList2, str)) {
            return m31023p1(arrayList, arrayList2, str, -1, 1);
        }
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    public int m31031u0() {
        ArrayList arrayList = this.f37739d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: u1 */
    void m31032u1(Fragment fragment) {
        this.f37733P.m31068r(fragment);
    }

    /* JADX INFO: renamed from: w */
    public final void m31033w(String str) {
        this.f37746k.remove(str);
        if (m30899P0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    /* JADX INFO: renamed from: w0 */
    FragmentContainer m31034w0() {
        return this.f37758w;
    }

    /* JADX INFO: renamed from: w1 */
    public void m31035w1(String str) {
        m30995c0(new RestoreBackStackState(str), false);
    }

    /* JADX INFO: renamed from: x0 */
    public Fragment m31036x0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentM31008j0 = m31008j0(string);
        if (fragmentM31008j0 == null) {
            m30897O1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentM31008j0;
    }

    /* JADX INFO: renamed from: x1 */
    boolean m31037x1(ArrayList arrayList, ArrayList arrayList2, String str) {
        BackStackState backStackState = (BackStackState) this.f37745j.remove(str);
        if (backStackState == null) {
            return false;
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BackStackRecord backStackRecord = (BackStackRecord) it.next();
            if (backStackRecord.f37609w) {
                Iterator it2 = backStackRecord.f37860c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = ((FragmentTransaction.C2330Op) it2.next()).f37878b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator it3 = backStackState.m30775a(this, map).iterator();
        while (true) {
            boolean z2 = false;
            while (it3.hasNext()) {
                if (((BackStackRecord) it3.next()).mo30757a(arrayList, arrayList2) || z2) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    /* JADX INFO: renamed from: y1 */
    void m31038y1(Parcelable parcelable) {
        FragmentStateManager fragmentStateManager;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f37757v.m30869f().getClassLoader());
                this.f37746k.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f37757v.m30869f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f37738c.m31125x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f37738c.m31123v();
        Iterator it = fragmentManagerState.f37791b.iterator();
        while (it.hasNext()) {
            Bundle bundleM31101B = this.f37738c.m31101B((String) it.next(), null);
            if (bundleM31101B != null) {
                Fragment fragmentM31063k = this.f37733P.m31063k(((FragmentState) bundleM31101B.getParcelable("state")).f37813c);
                if (fragmentM31063k != null) {
                    if (m30899P0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentM31063k);
                    }
                    fragmentStateManager = new FragmentStateManager(this.f37749n, this.f37738c, fragmentM31063k, bundleM31101B);
                } else {
                    fragmentStateManager = new FragmentStateManager(this.f37749n, this.f37738c, this.f37757v.m30869f().getClassLoader(), m31040z0(), bundleM31101B);
                }
                Fragment fragmentM31088k = fragmentStateManager.m31088k();
                fragmentM31088k.mSavedFragmentState = bundleM31101B;
                fragmentM31088k.mFragmentManager = this;
                if (m30899P0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentM31088k.mWho + "): " + fragmentM31088k);
                }
                fragmentStateManager.m31091o(this.f37757v.m30869f().getClassLoader());
                this.f37738c.m31119r(fragmentStateManager);
                fragmentStateManager.m31096t(this.f37756u);
            }
        }
        for (Fragment fragment : this.f37733P.m31065o()) {
            if (!this.f37738c.m31104c(fragment.mWho)) {
                if (m30899P0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f37791b);
                }
                this.f37733P.m31068r(fragment);
                fragment.mFragmentManager = this;
                FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.f37749n, this.f37738c, fragment);
                fragmentStateManager2.m31096t(1);
                fragmentStateManager2.m31089m();
                fragment.mRemoving = true;
                fragmentStateManager2.m31089m();
            }
        }
        this.f37738c.m31124w(fragmentManagerState.f37792c);
        if (fragmentManagerState.f37793d != null) {
            this.f37739d = new ArrayList(fragmentManagerState.f37793d.length);
            int i3 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f37793d;
                if (i3 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecord backStackRecordM30771b = backStackRecordStateArr[i3].m30771b(this);
                if (m30899P0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + backStackRecordM30771b.f37608v + "): " + backStackRecordM30771b);
                    PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                    backStackRecordM30771b.m30750C("  ", printWriter, false);
                    printWriter.close();
                }
                this.f37739d.add(backStackRecordM30771b);
                i3++;
            }
        } else {
            this.f37739d = null;
        }
        this.f37744i.set(fragmentManagerState.f37794f);
        String str3 = fragmentManagerState.f37795g;
        if (str3 != null) {
            Fragment fragmentM31008j0 = m31008j0(str3);
            this.f37760y = fragmentM31008j0;
            m30898P(fragmentM31008j0);
        }
        ArrayList arrayList = fragmentManagerState.f37796h;
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                this.f37745j.put((String) arrayList.get(i4), (BackStackState) fragmentManagerState.f37797i.get(i4));
            }
        }
        this.f37724G = new ArrayDeque(fragmentManagerState.f37798j);
    }

    /* JADX INFO: renamed from: z */
    FragmentStateManager m31039z(Fragment fragment) {
        FragmentStateManager fragmentStateManagerM31115n = this.f37738c.m31115n(fragment.mWho);
        if (fragmentStateManagerM31115n != null) {
            return fragmentStateManagerM31115n;
        }
        FragmentStateManager fragmentStateManager = new FragmentStateManager(this.f37749n, this.f37738c, fragment);
        fragmentStateManager.m31091o(this.f37757v.m30869f().getClassLoader());
        fragmentStateManager.m31096t(this.f37756u);
        return fragmentStateManager;
    }

    /* JADX INFO: renamed from: z0 */
    public FragmentFactory m31040z0() {
        FragmentFactory fragmentFactory = this.f37761z;
        if (fragmentFactory != null) {
            return fragmentFactory;
        }
        Fragment fragment = this.f37759x;
        return fragment != null ? fragment.mFragmentManager.m31040z0() : this.f37718A;
    }
}
