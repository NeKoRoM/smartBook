package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C23482G4;
import io.appmetrica.analytics.impl.C23758Rh;
import io.appmetrica.analytics.impl.C23892X7;
import io.appmetrica.analytics.impl.C23916Y7;
import io.appmetrica.analytics.impl.C23930Yl;
import io.appmetrica.analytics.impl.C23977ak;
import io.appmetrica.analytics.impl.C24465t6;
import io.appmetrica.analytics.impl.C24635zk;
import io.appmetrica.analytics.impl.InterfaceC23980an;

/* JADX INFO: loaded from: classes3.dex */
public class GenderAttribute {

    /* JADX INFO: renamed from: a */
    private final C24465t6 f166319a = new C24465t6("appmetrica_gender", new C23916Y7(), new C24635zk());

    /* JADX INFO: loaded from: classes7.dex */
    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");


        /* JADX INFO: renamed from: a */
        private final String f166321a;

        Gender(String str) {
            this.f166321a = str;
        }

        public String getStringValue() {
            return this.f166321a;
        }
    }

    GenderAttribute() {
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValue(@NonNull Gender gender) {
        String str = this.f166319a.f165758c;
        String stringValue = gender.getStringValue();
        C23892X7 c23892x7 = new C23892X7();
        C24465t6 c24465t6 = this.f166319a;
        return new UserProfileUpdate<>(new C23930Yl(str, stringValue, c23892x7, c24465t6.f165756a, new C23482G4(c24465t6.f165757b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueIfUndefined(@NonNull Gender gender) {
        String str = this.f166319a.f165758c;
        String stringValue = gender.getStringValue();
        C23892X7 c23892x7 = new C23892X7();
        C24465t6 c24465t6 = this.f166319a;
        return new UserProfileUpdate<>(new C23930Yl(str, stringValue, c23892x7, c24465t6.f165756a, new C23977ak(c24465t6.f165757b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueReset() {
        C24465t6 c24465t6 = this.f166319a;
        return new UserProfileUpdate<>(new C23758Rh(0, c24465t6.f165758c, c24465t6.f165756a, c24465t6.f165757b));
    }
}
