package ru.yoomoney.sdk.auth.passport.adapter.item;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.account.model.C26144a;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/adapter/item/SocialAccountListItem;", "", "oauthService", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "oauthServiceLinked", "", "icon", "", "title", "tag", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;ZIII)V", "getIcon", "()I", "getOauthService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "getOauthServiceLinked", "()Z", "getTag", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SocialAccountListItem {
    private final int icon;

    @NotNull
    private final OauthServiceProvider oauthService;
    private final boolean oauthServiceLinked;
    private final int tag;
    private final int title;

    public SocialAccountListItem(@NotNull OauthServiceProvider oauthService, boolean z2, @DrawableRes int i3, @StringRes int i4, @StringRes int i5) {
        Intrinsics.m151744j(oauthService, "oauthService");
        this.oauthService = oauthService;
        this.oauthServiceLinked = z2;
        this.icon = i3;
        this.title = i4;
        this.tag = i5;
    }

    public static /* synthetic */ SocialAccountListItem copy$default(SocialAccountListItem socialAccountListItem, OauthServiceProvider oauthServiceProvider, boolean z2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            oauthServiceProvider = socialAccountListItem.oauthService;
        }
        if ((i6 & 2) != 0) {
            z2 = socialAccountListItem.oauthServiceLinked;
        }
        boolean z3 = z2;
        if ((i6 & 4) != 0) {
            i3 = socialAccountListItem.icon;
        }
        int i7 = i3;
        if ((i6 & 8) != 0) {
            i4 = socialAccountListItem.title;
        }
        int i8 = i4;
        if ((i6 & 16) != 0) {
            i5 = socialAccountListItem.tag;
        }
        return socialAccountListItem.copy(oauthServiceProvider, z3, i7, i8, i5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOauthServiceLinked() {
        return this.oauthServiceLinked;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTag() {
        return this.tag;
    }

    @NotNull
    public final SocialAccountListItem copy(@NotNull OauthServiceProvider oauthService, boolean oauthServiceLinked, @DrawableRes int icon, @StringRes int title, @StringRes int tag) {
        Intrinsics.m151744j(oauthService, "oauthService");
        return new SocialAccountListItem(oauthService, oauthServiceLinked, icon, title, tag);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialAccountListItem)) {
            return false;
        }
        SocialAccountListItem socialAccountListItem = (SocialAccountListItem) other;
        return this.oauthService == socialAccountListItem.oauthService && this.oauthServiceLinked == socialAccountListItem.oauthServiceLinked && this.icon == socialAccountListItem.icon && this.title == socialAccountListItem.title && this.tag == socialAccountListItem.tag;
    }

    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    public final boolean getOauthServiceLinked() {
        return this.oauthServiceLinked;
    }

    public final int getTag() {
        return this.tag;
    }

    public final int getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int hashCode() {
        int iHashCode = this.oauthService.hashCode() * 31;
        boolean z2 = this.oauthServiceLinked;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return this.tag + C26144a.m166007a(this.title, C26144a.m166007a(this.icon, (iHashCode + r2) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "SocialAccountListItem(oauthService=" + this.oauthService + ", oauthServiceLinked=" + this.oauthServiceLinked + ", icon=" + this.icon + ", title=" + this.title + ", tag=" + this.tag + ")";
    }
}
