package ru.yoomoney.sdk.auth.nickname;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p507navigation.NavArgs;
import java.util.HashMap;
import ru.yoomoney.sdk.auth.api.account.select.C26181d;
import ru.yoomoney.sdk.auth.api.account.select.C26184f;

/* JADX INFO: loaded from: classes8.dex */
public class NicknameFragmentArgs implements NavArgs {
    private final HashMap arguments;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder() {
            this.arguments = new HashMap();
        }

        public Builder(@NonNull NicknameFragmentArgs nicknameFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(nicknameFragmentArgs.arguments);
        }

        @NonNull
        public NicknameFragmentArgs build() {
            return new NicknameFragmentArgs(this.arguments);
        }

        @Nullable
        public String getNickname() {
            return (String) this.arguments.get("nickname");
        }

        @NonNull
        public Builder setNickname(@Nullable String str) {
            this.arguments.put("nickname", str);
            return this;
        }
    }

    private NicknameFragmentArgs() {
        this.arguments = new HashMap();
    }

    private NicknameFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }

    @NonNull
    public static NicknameFragmentArgs fromBundle(@NonNull Bundle bundle) {
        NicknameFragmentArgs nicknameFragmentArgs = new NicknameFragmentArgs();
        if (C26184f.m166016a(NicknameFragmentArgs.class, bundle, "nickname")) {
            nicknameFragmentArgs.arguments.put("nickname", bundle.getString("nickname"));
        } else {
            nicknameFragmentArgs.arguments.put("nickname", null);
        }
        return nicknameFragmentArgs;
    }

    @NonNull
    public static NicknameFragmentArgs fromSavedStateHandle(@NonNull SavedStateHandle savedStateHandle) {
        NicknameFragmentArgs nicknameFragmentArgs = new NicknameFragmentArgs();
        if (savedStateHandle.m31432e("nickname")) {
            nicknameFragmentArgs.arguments.put("nickname", (String) savedStateHandle.m31433f("nickname"));
        } else {
            nicknameFragmentArgs.arguments.put("nickname", null);
        }
        return nicknameFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NicknameFragmentArgs nicknameFragmentArgs = (NicknameFragmentArgs) obj;
        if (this.arguments.containsKey("nickname") != nicknameFragmentArgs.arguments.containsKey("nickname")) {
            return false;
        }
        return getNickname() == null ? nicknameFragmentArgs.getNickname() == null : getNickname().equals(nicknameFragmentArgs.getNickname());
    }

    @Nullable
    public String getNickname() {
        return (String) this.arguments.get("nickname");
    }

    public int hashCode() {
        return (getNickname() != null ? getNickname().hashCode() : 0) + 31;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("nickname", this.arguments.containsKey("nickname") ? (String) this.arguments.get("nickname") : null);
        return bundle;
    }

    @NonNull
    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        savedStateHandle.m31436j("nickname", this.arguments.containsKey("nickname") ? (String) this.arguments.get("nickname") : null);
        return savedStateHandle;
    }

    public String toString() {
        StringBuilder sbM166014a = C26181d.m166014a("NicknameFragmentArgs{nickname=");
        sbM166014a.append(getNickname());
        sbM166014a.append("}");
        return sbM166014a.toString();
    }
}
