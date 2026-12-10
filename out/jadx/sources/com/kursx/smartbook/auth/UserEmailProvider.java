package com.kursx.smartbook.auth;

import com.google.android.gms.common.Scopes;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.Profile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/auth/UserEmailProvider;", "", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "<init>", "(Lcom/kursx/smartbook/shared/Profile;)V", "", "a", "()Ljava/lang/String;", "Lcom/kursx/smartbook/shared/Profile;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UserEmailProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Profile profile;

    public UserEmailProvider(Profile profile) {
        Intrinsics.m151744j(profile, "profile");
        this.profile = profile;
    }

    /* JADX INFO: renamed from: a */
    public final String m100153a() {
        UserDto userDto = (UserDto) this.profile.getUser().getValue();
        if (userDto != null) {
            return userDto.getEmail();
        }
        return null;
    }
}
