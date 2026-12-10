package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class NavigationBarPresenter implements MenuPresenter {

    /* JADX INFO: renamed from: b */
    private MenuBuilder f83920b;

    /* JADX INFO: renamed from: c */
    private NavigationBarMenuView f83921c;

    /* JADX INFO: renamed from: d */
    private boolean f83922d = false;

    /* JADX INFO: renamed from: f */
    private int f83923f;

    /* JADX INFO: loaded from: classes4.dex */
    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.navigation.NavigationBarPresenter.SavedState.1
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
        int f83924b;

        /* JADX INFO: renamed from: c */
        ParcelableSparseArray f83925c;

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f83924b = parcel.readInt();
            this.f83925c = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f83924b);
            parcel.writeParcelable(this.f83925c, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m77169a(int i3) {
        this.f83923f = i3;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: c */
    public boolean mo1022c(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: d */
    public Parcelable mo1051d() {
        SavedState savedState = new SavedState();
        savedState.f83924b = this.f83921c.getSelectedItemId();
        savedState.f83925c = BadgeUtils.m75045e(this.f83921c.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        if (this.f83922d) {
            return;
        }
        if (z2) {
            this.f83921c.m77163c();
        } else {
            this.f83921c.m77168m();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: f */
    public boolean mo1024f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: g */
    public boolean mo1025g(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f83923f;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: h */
    public void mo1026h(Context context, MenuBuilder menuBuilder) {
        this.f83920b = menuBuilder;
        this.f83921c.mo1066d(menuBuilder);
    }

    /* JADX INFO: renamed from: j */
    public void m77170j(NavigationBarMenuView navigationBarMenuView) {
        this.f83921c = navigationBarMenuView;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: k */
    public void mo1053k(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f83921c.m77167l(savedState.f83924b);
            this.f83921c.m77166k(BadgeUtils.m75044d(this.f83921c.getContext(), savedState.f83925c));
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public void m77171m(boolean z2) {
        this.f83922d = z2;
    }
}
