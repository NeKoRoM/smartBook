package com.google.android.gms.games.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.android.gms.games.video.VideoCapabilities;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.adapters.pangle.PangleAdapter;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzca extends com.google.android.gms.internal.games.zzb implements zzcb {
    public zzca() {
        super("com.google.android.gms.games.internal.IGamesCallbacks");
    }

    @Override // com.google.android.gms.internal.games.zzb
    protected final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 6001 || i3 == 6002) {
            parcel.readString();
            com.google.android.gms.internal.games.zzc.zzb(parcel);
        } else if (i3 == 12011) {
            DataHolder dataHolder = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
            com.google.android.gms.internal.games.zzc.zzb(parcel);
            zzf(dataHolder);
        } else if (i3 == 12012) {
            int i5 = parcel.readInt();
            String string = parcel.readString();
            com.google.android.gms.internal.games.zzc.zzb(parcel);
            zzr(i5, string);
        } else if (i3 == 13001) {
            com.google.android.gms.internal.games.zzc.zzb(parcel);
        } else if (i3 == 13002) {
            parcel.readInt();
            com.google.android.gms.internal.games.zzc.zzb(parcel);
        } else if (i3 == 19001) {
            int i6 = parcel.readInt();
            VideoCapabilities videoCapabilities = (VideoCapabilities) com.google.android.gms.internal.games.zzc.zza(parcel, VideoCapabilities.CREATOR);
            com.google.android.gms.internal.games.zzc.zzb(parcel);
            zzv(i6, videoCapabilities);
        } else if (i3 != 19002) {
            switch (i3) {
                case 5001:
                    parcel.readInt();
                    parcel.readString();
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    break;
                case IronSourceConstants.errorCode_isReadyException /* 5002 */:
                    DataHolder dataHolder2 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzc(dataHolder2);
                    break;
                case IronSourceConstants.errorCode_loadInProgress /* 5003 */:
                    int i7 = parcel.readInt();
                    String string2 = parcel.readString();
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzb(i7, string2);
                    break;
                case IronSourceConstants.errorCode_showInProgress /* 5004 */:
                    DataHolder dataHolder3 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzj(dataHolder3);
                    break;
                case IronSourceConstants.errorCode_loadException /* 5005 */:
                    Parcelable.Creator<DataHolder> creator = DataHolder.CREATOR;
                    DataHolder dataHolder4 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, creator);
                    DataHolder dataHolder5 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, creator);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzi(dataHolder4, dataHolder5);
                    break;
                case IronSourceConstants.errorCode_showFailed /* 5006 */:
                    DataHolder dataHolder6 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzn(dataHolder6);
                    break;
                case IronSourceConstants.errorCode_initSuccess /* 5007 */:
                    DataHolder dataHolder7 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzm(dataHolder7);
                    break;
                case IronSourceConstants.errorCode_initFailed /* 5008 */:
                    DataHolder dataHolder8 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzg(dataHolder8);
                    break;
                case IronSourceConstants.errorCode_adClosed /* 5009 */:
                    DataHolder dataHolder9 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    zzh(dataHolder9);
                    break;
                case IronSourceConstants.errorCode_destroy /* 5010 */:
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    break;
                case IronSourceConstants.errorCode_internal /* 5011 */:
                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                    break;
                default:
                    switch (i3) {
                        case 5016:
                            zzo();
                            break;
                        case 5017:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5018:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5019:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5020:
                            parcel.readInt();
                            parcel.readString();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5021:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5022:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5023:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5024:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5025:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5026:
                            parcel.createStringArray();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5027:
                            parcel.createStringArray();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5028:
                            parcel.createStringArray();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5029:
                            parcel.createStringArray();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5030:
                            parcel.createStringArray();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5031:
                            parcel.createStringArray();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5032:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5033:
                            parcel.readInt();
                            parcel.readInt();
                            parcel.readString();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5034:
                            parcel.readInt();
                            parcel.readString();
                            com.google.android.gms.internal.games.zzc.zzg(parcel);
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5035:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5036:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5037:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5038:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5039:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 5040:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 9001:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 11001:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case SafetyNetStatusCodes.SAFE_BROWSING_MISSING_API_KEY /* 12001 */:
                            DataHolder dataHolder10 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            zzt(dataHolder10);
                            break;
                        case 14001:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 15001:
                            DataHolder dataHolder11 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            zzl(dataHolder11);
                            break;
                        case 17002:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 19008:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 19009:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 19010:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case PangleAdapter.PANGLE_NO_FILL_ERROR_CODE /* 20001 */:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20002:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20003:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20004:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20005:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20006:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20007:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20008:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20009:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20012:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 20019:
                            int i8 = parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            zzd(i8);
                            break;
                        case 20020:
                            int i9 = parcel.readInt();
                            Bundle bundle = (Bundle) com.google.android.gms.internal.games.zzc.zza(parcel, Bundle.CREATOR);
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            zze(i9, bundle);
                            break;
                        case 23001:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 23002:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 23003:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 23004:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 23005:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 24002:
                            com.google.android.gms.internal.games.zzc.zzg(parcel);
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 25002:
                            parcel.readString();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 25003:
                            parcel.readString();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 25004:
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        case 25005:
                            parcel.readInt();
                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                            break;
                        default:
                            switch (i3) {
                                case GamesStatusCodes.STATUS_MILESTONE_CLAIM_FAILED /* 8001 */:
                                    DataHolder dataHolder12 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    zzk(dataHolder12);
                                    break;
                                case GamesStatusCodes.STATUS_QUEST_NO_LONGER_AVAILABLE /* 8002 */:
                                    parcel.readInt();
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case GamesStatusCodes.STATUS_QUEST_NOT_STARTED /* 8003 */:
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8004:
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8005:
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8006:
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8007:
                                    parcel.readInt();
                                    parcel.readString();
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8008:
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8009:
                                    parcel.readString();
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                case 8010:
                                    parcel.readString();
                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                    break;
                                default:
                                    switch (i3) {
                                        case GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED /* 10001 */:
                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                            break;
                                        case GamesActivityResultCodes.RESULT_SIGN_IN_FAILED /* 10002 */:
                                            parcel.readString();
                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                            break;
                                        case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                            break;
                                        case GamesActivityResultCodes.RESULT_APP_MISCONFIGURED /* 10004 */:
                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                            break;
                                        case 10005:
                                            parcel.readInt();
                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                            break;
                                        case GamesActivityResultCodes.RESULT_NETWORK_FAILURE /* 10006 */:
                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                            break;
                                        default:
                                            switch (i3) {
                                                case SafetyNetStatusCodes.VERIFY_APPS_INTERNAL_ERROR /* 12004 */:
                                                    DataHolder dataHolder13 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                                                    Contents contents = (Contents) com.google.android.gms.internal.games.zzc.zza(parcel, Contents.CREATOR);
                                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                    zzs(dataHolder13, contents);
                                                    break;
                                                case SafetyNetStatusCodes.VERIFY_APPS_NOT_ENABLED /* 12005 */:
                                                    DataHolder dataHolder14 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                    zzp(dataHolder14);
                                                    break;
                                                case SafetyNetStatusCodes.UNSUPPORTED_SDK_VERSION /* 12006 */:
                                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                    break;
                                                case SafetyNetStatusCodes.RECAPTCHA_INVALID_SITEKEY /* 12007 */:
                                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                    break;
                                                case SafetyNetStatusCodes.RECAPTCHA_INVALID_KEYTYPE /* 12008 */:
                                                    com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                    break;
                                                default:
                                                    switch (i3) {
                                                        case SafetyNetStatusCodes.SAFE_BROWSING_LIST_PARSE_ERROR /* 12014 */:
                                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                            break;
                                                        case SafetyNetStatusCodes.PACKAGE_WARNING_IN_PROGRESS /* 12015 */:
                                                            parcel.readInt();
                                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                            break;
                                                        case 12016:
                                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                            break;
                                                        case SafetyNetStatusCodes.REMOVE_HARMFULAPP_ACTION_NOT_RESOLVED /* 12017 */:
                                                            DataHolder dataHolder15 = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcel, DataHolder.CREATOR);
                                                            String string3 = parcel.readString();
                                                            Parcelable.Creator<Contents> creator2 = Contents.CREATOR;
                                                            Contents contents2 = (Contents) com.google.android.gms.internal.games.zzc.zza(parcel, creator2);
                                                            Contents contents3 = (Contents) com.google.android.gms.internal.games.zzc.zza(parcel, creator2);
                                                            Contents contents4 = (Contents) com.google.android.gms.internal.games.zzc.zza(parcel, creator2);
                                                            com.google.android.gms.internal.games.zzc.zzb(parcel);
                                                            zzq(dataHolder15, string3, contents2, contents3, contents4);
                                                            break;
                                                        default:
                                                            return false;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            int i10 = parcel.readInt();
            boolean zZzg = com.google.android.gms.internal.games.zzc.zzg(parcel);
            com.google.android.gms.internal.games.zzc.zzb(parcel);
            zzu(i10, zZzg);
        }
        parcel2.writeNoException();
        return true;
    }
}
