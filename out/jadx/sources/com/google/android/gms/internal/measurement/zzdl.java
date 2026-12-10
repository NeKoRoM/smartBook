package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzdl extends zzbu implements zzdj {
    zzdl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void beginAdUnitExposure(String str, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeLong(j3);
        zzb(23, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, bundle);
        zzb(9, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void clearMeasurementEnabled(long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeLong(j3);
        zzb(43, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void endAdUnitExposure(String str, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeLong(j3);
        zzb(24, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void generateEventId(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(22, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getAppInstanceId(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(20, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getCachedAppInstanceId(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(19, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getConditionalUserProperties(String str, String str2, zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(10, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getCurrentScreenClass(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(17, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getCurrentScreenName(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(16, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getGmpAppId(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(21, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getMaxUserProperties(String str, zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(6, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getSessionId(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(46, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getTestFlag(zzdo zzdoVar, int i3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        parcelM74687a_.writeInt(i3);
        zzb(38, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void getUserProperties(String str, String str2, boolean z2, zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, z2);
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(5, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void initForTests(Map map) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeMap(map);
        zzb(37, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void initialize(IObjectWrapper iObjectWrapper, zzdw zzdwVar, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        zzbw.zza(parcelM74687a_, zzdwVar);
        parcelM74687a_.writeLong(j3);
        zzb(1, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void isDataCollectionEnabled(zzdo zzdoVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdoVar);
        zzb(40, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z3, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, bundle);
        zzbw.zza(parcelM74687a_, z2);
        zzbw.zza(parcelM74687a_, z3);
        parcelM74687a_.writeLong(j3);
        zzb(2, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void logEventAndBundle(String str, String str2, Bundle bundle, zzdo zzdoVar, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, bundle);
        zzbw.zza(parcelM74687a_, zzdoVar);
        parcelM74687a_.writeLong(j3);
        zzb(3, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void logHealthData(int i3, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeInt(i3);
        parcelM74687a_.writeString(str);
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        zzbw.zza(parcelM74687a_, iObjectWrapper2);
        zzbw.zza(parcelM74687a_, iObjectWrapper3);
        zzb(33, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        zzbw.zza(parcelM74687a_, bundle);
        parcelM74687a_.writeLong(j3);
        zzb(27, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        parcelM74687a_.writeLong(j3);
        zzb(28, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivityPaused(IObjectWrapper iObjectWrapper, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        parcelM74687a_.writeLong(j3);
        zzb(29, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivityResumed(IObjectWrapper iObjectWrapper, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        parcelM74687a_.writeLong(j3);
        zzb(30, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzdo zzdoVar, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        zzbw.zza(parcelM74687a_, zzdoVar);
        parcelM74687a_.writeLong(j3);
        zzb(31, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivityStarted(IObjectWrapper iObjectWrapper, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        parcelM74687a_.writeLong(j3);
        zzb(25, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void onActivityStopped(IObjectWrapper iObjectWrapper, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        parcelM74687a_.writeLong(j3);
        zzb(26, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void performAction(Bundle bundle, zzdo zzdoVar, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, bundle);
        zzbw.zza(parcelM74687a_, zzdoVar);
        parcelM74687a_.writeLong(j3);
        zzb(32, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void registerOnMeasurementEventListener(zzdp zzdpVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdpVar);
        zzb(35, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void resetAnalyticsData(long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeLong(j3);
        zzb(12, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setConditionalUserProperty(Bundle bundle, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, bundle);
        parcelM74687a_.writeLong(j3);
        zzb(8, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setConsent(Bundle bundle, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, bundle);
        parcelM74687a_.writeLong(j3);
        zzb(44, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setConsentThirdParty(Bundle bundle, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, bundle);
        parcelM74687a_.writeLong(j3);
        zzb(45, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        parcelM74687a_.writeLong(j3);
        zzb(15, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setDataCollectionEnabled(boolean z2) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, z2);
        zzb(39, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setDefaultEventParameters(Bundle bundle) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, bundle);
        zzb(42, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setEventInterceptor(zzdp zzdpVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdpVar);
        zzb(34, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setInstanceIdProvider(zzdu zzduVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzduVar);
        zzb(18, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setMeasurementEnabled(boolean z2, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, z2);
        parcelM74687a_.writeLong(j3);
        zzb(11, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setMinimumSessionDuration(long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeLong(j3);
        zzb(13, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setSessionTimeoutDuration(long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeLong(j3);
        zzb(14, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setSgtmDebugInfo(Intent intent) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, intent);
        zzb(48, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setUserId(String str, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeLong(j3);
        zzb(7, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z2, long j3) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        parcelM74687a_.writeString(str);
        parcelM74687a_.writeString(str2);
        zzbw.zza(parcelM74687a_, iObjectWrapper);
        zzbw.zza(parcelM74687a_, z2);
        parcelM74687a_.writeLong(j3);
        zzb(4, parcelM74687a_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdj
    public final void unregisterOnMeasurementEventListener(zzdp zzdpVar) throws RemoteException {
        Parcel parcelM74687a_ = m74687a_();
        zzbw.zza(parcelM74687a_, zzdpVar);
        zzb(36, parcelM74687a_);
    }
}
