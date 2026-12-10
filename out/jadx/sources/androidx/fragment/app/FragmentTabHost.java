package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.TabHost;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* JADX INFO: renamed from: b */
    private final ArrayList f37845b;

    /* JADX INFO: renamed from: c */
    private Context f37846c;

    /* JADX INFO: renamed from: d */
    private FragmentManager f37847d;

    /* JADX INFO: renamed from: f */
    private int f37848f;

    /* JADX INFO: renamed from: g */
    private TabHost.OnTabChangeListener f37849g;

    /* JADX INFO: renamed from: h */
    private TabInfo f37850h;

    /* JADX INFO: renamed from: i */
    private boolean f37851i;

    /* JADX INFO: loaded from: classes13.dex */
    static class DummyTabFactory implements TabHost.TabContentFactory {

        /* JADX INFO: renamed from: a */
        private final Context f37852a;

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f37852a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.fragment.app.FragmentTabHost.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        String f37853b;

        SavedState(Parcel parcel) {
            super(parcel);
            this.f37853b = parcel.readString();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f37853b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f37853b);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class TabInfo {

        /* JADX INFO: renamed from: a */
        final String f37854a;

        /* JADX INFO: renamed from: b */
        final Class f37855b;

        /* JADX INFO: renamed from: c */
        final Bundle f37856c;

        /* JADX INFO: renamed from: d */
        Fragment f37857d;
    }

    /* JADX INFO: renamed from: a */
    private FragmentTransaction m31128a(String str, FragmentTransaction fragmentTransaction) {
        Fragment fragment;
        TabInfo tabInfoM31129b = m31129b(str);
        if (this.f37850h != tabInfoM31129b) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.f37847d.m31024q();
            }
            TabInfo tabInfo = this.f37850h;
            if (tabInfo != null && (fragment = tabInfo.f37857d) != null) {
                fragmentTransaction.mo30762n(fragment);
            }
            if (tabInfoM31129b != null) {
                Fragment fragment2 = tabInfoM31129b.f37857d;
                if (fragment2 == null) {
                    Fragment fragmentInstantiate = this.f37847d.m31040z0().instantiate(this.f37846c.getClassLoader(), tabInfoM31129b.f37855b.getName());
                    tabInfoM31129b.f37857d = fragmentInstantiate;
                    fragmentInstantiate.setArguments(tabInfoM31129b.f37856c);
                    fragmentTransaction.m31133c(this.f37848f, tabInfoM31129b.f37857d, tabInfoM31129b.f37854a);
                } else {
                    fragmentTransaction.m31139i(fragment2);
                }
            }
            this.f37850h = tabInfoM31129b;
        }
        return fragmentTransaction;
    }

    /* JADX INFO: renamed from: b */
    private TabInfo m31129b(String str) {
        int size = this.f37845b.size();
        for (int i3 = 0; i3 < size; i3++) {
            TabInfo tabInfo = (TabInfo) this.f37845b.get(i3);
            if (tabInfo.f37854a.equals(str)) {
                return tabInfo;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f37845b.size();
        FragmentTransaction fragmentTransactionM31024q = null;
        for (int i3 = 0; i3 < size; i3++) {
            TabInfo tabInfo = (TabInfo) this.f37845b.get(i3);
            Fragment fragmentM31016m0 = this.f37847d.m31016m0(tabInfo.f37854a);
            tabInfo.f37857d = fragmentM31016m0;
            if (fragmentM31016m0 != null && !fragmentM31016m0.isDetached()) {
                if (tabInfo.f37854a.equals(currentTabTag)) {
                    this.f37850h = tabInfo;
                } else {
                    if (fragmentTransactionM31024q == null) {
                        fragmentTransactionM31024q = this.f37847d.m31024q();
                    }
                    fragmentTransactionM31024q.mo30762n(tabInfo.f37857d);
                }
            }
        }
        this.f37851i = true;
        FragmentTransaction fragmentTransactionM31128a = m31128a(currentTabTag, fragmentTransactionM31024q);
        if (fragmentTransactionM31128a != null) {
            fragmentTransactionM31128a.mo30758j();
            this.f37847d.m31005i0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f37851i = false;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f37853b);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f37853b = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        FragmentTransaction fragmentTransactionM31128a;
        if (this.f37851i && (fragmentTransactionM31128a = m31128a(str, null)) != null) {
            fragmentTransactionM31128a.mo30758j();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f37849g;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.f37849g = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }
}
