package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.ExternalAttribution;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fa */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23464Fa extends InterfaceC23340Aa, InterfaceC24445sc {
    /* JADX INFO: renamed from: a */
    void mo144152a(@Nullable Activity activity);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144062a(@Nullable Location location);

    /* JADX INFO: renamed from: a */
    void mo144153a(@NonNull AnrListener anrListener);

    /* JADX INFO: renamed from: a */
    void mo144154a(@NonNull ExternalAttribution externalAttribution);

    /* JADX INFO: renamed from: a */
    void mo144155a(@NonNull C23403Cn c23403Cn);

    /* JADX INFO: renamed from: a */
    void mo144156a(@NonNull EnumC24328o enumC24328o);

    @Override // io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo143935a(@NonNull String str);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144064a(String str, String str2);

    /* JADX INFO: renamed from: a */
    void mo144157a(@NonNull String str, boolean z2);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144065a(boolean z2);

    /* JADX INFO: renamed from: b */
    void mo144158b(@Nullable Activity activity);

    /* JADX INFO: renamed from: b */
    void mo144159b(@NonNull String str);

    @Override // io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: b */
    /* synthetic */ void mo143936b(@NonNull String str, @Nullable String str2);

    @Override // io.appmetrica.analytics.impl.InterfaceC23340Aa
    /* JADX INFO: renamed from: b */
    /* synthetic */ boolean mo143937b();

    /* JADX INFO: renamed from: c */
    void mo144160c();

    /* JADX INFO: renamed from: g */
    List<String> mo144161g();
}
