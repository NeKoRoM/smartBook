package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC23743R2;
import io.appmetrica.analytics.impl.C23482G4;
import io.appmetrica.analytics.impl.C23758Rh;
import io.appmetrica.analytics.impl.C23892X7;
import io.appmetrica.analytics.impl.C23916Y7;
import io.appmetrica.analytics.impl.C23930Yl;
import io.appmetrica.analytics.impl.C23977ak;
import io.appmetrica.analytics.impl.C24465t6;
import io.appmetrica.analytics.impl.C24635zk;
import io.appmetrica.analytics.impl.InterfaceC23980an;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class BirthDateAttribute {

    /* JADX INFO: renamed from: a */
    private final C24465t6 f166316a = new C24465t6("appmetrica_birth_date", new C23916Y7(), new C24635zk());

    BirthDateAttribute() {
    }

    /* JADX INFO: renamed from: a */
    final UserProfileUpdate m146052a(Calendar calendar, String str, AbstractC23743R2 abstractC23743R2) {
        return new UserProfileUpdate(new C23930Yl(this.f166316a.f165758c, new SimpleDateFormat(str).format(calendar.getTime()), new C23892X7(), new C23916Y7(), abstractC23743R2));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withAge(int i3) {
        int i4 = Calendar.getInstance(Locale.US).get(1) - i3;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        return m146052a(gregorianCalendar, "yyyy", new C23482G4(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withAgeIfUndefined(int i3) {
        int i4 = Calendar.getInstance(Locale.US).get(1) - i3;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i4);
        return m146052a(gregorianCalendar, "yyyy", new C23977ak(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDate(int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        return m146052a(gregorianCalendar, "yyyy", new C23482G4(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDate(int i3, int i4) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i4 - 1);
        gregorianCalendar.set(5, 1);
        return m146052a(gregorianCalendar, "yyyy-MM", new C23482G4(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDate(int i3, int i4, int i5) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i4 - 1);
        gregorianCalendar.set(5, i5);
        return m146052a(gregorianCalendar, "yyyy-MM-dd", new C23482G4(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDate(@NonNull Calendar calendar) {
        return m146052a(calendar, "yyyy-MM-dd", new C23482G4(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDateIfUndefined(int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        return m146052a(gregorianCalendar, "yyyy", new C23977ak(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDateIfUndefined(int i3, int i4) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i4 - 1);
        gregorianCalendar.set(5, 1);
        return m146052a(gregorianCalendar, "yyyy-MM", new C23977ak(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDateIfUndefined(int i3, int i4, int i5) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i4 - 1);
        gregorianCalendar.set(5, i5);
        return m146052a(gregorianCalendar, "yyyy-MM-dd", new C23977ak(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withBirthDateIfUndefined(@NonNull Calendar calendar) {
        return m146052a(calendar, "yyyy-MM-dd", new C23977ak(this.f166316a.f165757b));
    }

    public UserProfileUpdate<? extends InterfaceC23980an> withValueReset() {
        return new UserProfileUpdate<>(new C23758Rh(0, this.f166316a.f165758c, new C23916Y7(), new C24635zk()));
    }
}
