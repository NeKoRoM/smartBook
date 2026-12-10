package com.monetization.ads.core.identifiers.p343ad.gms.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.yandex.mobile.ads.impl.InterfaceC21593fb;
import com.yandex.mobile.ads.impl.dl0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/monetization/ads/core/identifiers/ad/gms/service/GmsServiceAdvertisingInfoReader;", "Lcom/yandex/mobile/ads/impl/fb;", "Landroid/os/IInterface;", "Landroid/os/IBinder;", "asBinder", "()Landroid/os/IBinder;", "", "readAdvertisingId", "()Ljava/lang/String;", "", "readAdTrackingLimited", "()Ljava/lang/Boolean;", "binder", "<init>", "(Landroid/os/IBinder;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class GmsServiceAdvertisingInfoReader implements InterfaceC21593fb, IInterface {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final IBinder f127342a;

    public GmsServiceAdvertisingInfoReader(@NotNull IBinder binder) {
        Intrinsics.m151744j(binder, "binder");
        this.f127342a = binder;
    }

    @Override // android.os.IInterface
    @NotNull
    public IBinder asBinder() {
        return this.f127342a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21593fb
    @Nullable
    public Boolean readAdTrackingLimited() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.m151743i(parcelObtain, "obtain(...)");
        Parcel parcelObtain2 = Parcel.obtain();
        Intrinsics.m151743i(parcelObtain2, "obtain(...)");
        try {
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                parcelObtain.writeInt(1);
                this.f127342a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                if (parcelObtain2.readInt() == 0) {
                    z2 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return boolValueOf;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21593fb
    @Nullable
    public String readAdvertisingId() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.m151743i(parcelObtain, "obtain(...)");
        Parcel parcelObtain2 = Parcel.obtain();
        Intrinsics.m151743i(parcelObtain2, "obtain(...)");
        try {
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f127342a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String string = parcelObtain2.readString();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
