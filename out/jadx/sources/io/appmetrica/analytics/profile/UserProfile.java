package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.InterfaceC23980an;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class UserProfile {

    /* JADX INFO: renamed from: a */
    private final List f166325a;

    /* JADX INFO: loaded from: classes6.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final LinkedList f166326a;

        private Builder() {
            this.f166326a = new LinkedList();
        }

        /* synthetic */ Builder(int i3) {
            this();
        }

        public Builder apply(@NonNull UserProfileUpdate<? extends InterfaceC23980an> userProfileUpdate) {
            this.f166326a.add(userProfileUpdate);
            return this;
        }

        @NonNull
        public UserProfile build() {
            return new UserProfile(this.f166326a, 0);
        }
    }

    private UserProfile(LinkedList linkedList) {
        this.f166325a = CollectionUtils.unmodifiableListCopy(linkedList);
    }

    /* synthetic */ UserProfile(LinkedList linkedList, int i3) {
        this(linkedList);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(0);
    }

    @NonNull
    public List<UserProfileUpdate<? extends InterfaceC23980an>> getUserProfileUpdates() {
        return this.f166325a;
    }
}
