package ru.yoomoney.sdk.auth.passport.adapter.item;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.account.model.SocialAccount;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/adapter/item/SocialAccountResourceManager;", "", "()V", "createList", "", "Lru/yoomoney/sdk/auth/passport/adapter/item/SocialAccountListItem;", "socialAccounts", "Lru/yoomoney/sdk/auth/api/account/model/SocialAccount;", "getActionResId", "", "serviceLinked", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocialAccountResourceManager {

    @NotNull
    public static final SocialAccountResourceManager INSTANCE = new SocialAccountResourceManager();

    private SocialAccountResourceManager() {
    }

    private final int getActionResId(boolean serviceLinked) {
        return serviceLinked ? C26106R.string.auth_passport_profile_social_account_unlink_action : C26106R.string.auth_passport_profile_social_account_link_action;
    }

    @NotNull
    public final List<SocialAccountListItem> createList(@Nullable List<SocialAccount> socialAccounts) {
        SocialAccount socialAccount;
        Object next;
        ArrayList arrayList = new ArrayList();
        Object obj = null;
        if (socialAccounts != null) {
            Iterator<T> it = socialAccounts.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((SocialAccount) next).getService() != OauthServiceProvider.SBER);
            socialAccount = (SocialAccount) next;
        } else {
            socialAccount = null;
        }
        boolean z2 = socialAccount != null;
        if (socialAccounts != null) {
            for (Object obj2 : socialAccounts) {
                if (((SocialAccount) obj2).getService() == OauthServiceProvider.VK) {
                    obj = obj2;
                    break;
                }
            }
            obj = (SocialAccount) obj;
        }
        boolean z3 = obj != null;
        arrayList.add(new SocialAccountListItem(OauthServiceProvider.SBER, z2, C26106R.drawable.ic_sber_logo, C26106R.string.auth_social_account_name_sber_id, getActionResId(z2)));
        arrayList.add(new SocialAccountListItem(OauthServiceProvider.VK, z3, C26106R.drawable.ic_vk_logo, C26106R.string.auth_social_account_name_vk_id, getActionResId(z3)));
        return arrayList;
    }
}
