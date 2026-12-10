package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class UserProfile {

    /* JADX INFO: renamed from: a */
    private final List f149487a;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final LinkedList f149488a = new LinkedList();

        Builder() {
        }

        public Builder apply(@NonNull UserProfileUpdate<? extends InterfaceC20034Hf> userProfileUpdate) {
            this.f149488a.add(userProfileUpdate);
            return this;
        }

        @NonNull
        public UserProfile build() {
            return new UserProfile(this.f149488a);
        }
    }

    private UserProfile(List list) {
        this.f149487a = Collections.unmodifiableList(list);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public List<UserProfileUpdate<? extends InterfaceC20034Hf>> getUserProfileUpdates() {
        return this.f149487a;
    }
}
