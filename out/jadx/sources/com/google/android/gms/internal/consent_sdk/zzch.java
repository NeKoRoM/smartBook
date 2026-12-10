package com.google.android.gms.internal.consent_sdk;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class zzch {

    @Nullable
    public String zza;

    @Nullable
    public String zzb;

    @Nullable
    public String zzc;
    public int zzf = 1;
    public List zzd = Collections.emptyList();
    public List zze = Collections.emptyList();
    public int zzg = 1;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    public static zzch zza(JsonReader jsonReader) throws IOException {
        byte b3;
        byte b4;
        int i3;
        zzch zzchVar = new zzch();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            int i4 = 6;
            int i5 = 3;
            switch (jsonReader.nextName()) {
                case "consent_signal":
                    String strNextString = jsonReader.nextString();
                    switch (strNextString) {
                        case "CONSENT_SIGNAL_UNKNOWN":
                            i4 = 1;
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_PERSONALIZED_ADS":
                            i4 = 2;
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_NON_PERSONALIZED_ADS":
                            i4 = 3;
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_SUFFICIENT":
                            i4 = 4;
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_COLLECT_CONSENT":
                            i4 = 5;
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_NOT_REQUIRED":
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_ERROR":
                            i4 = 7;
                            zzchVar.zzf = i4;
                            break;
                        case "CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION":
                            i4 = 8;
                            zzchVar.zzf = i4;
                            break;
                        default:
                            throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                    }
                    break;
                case "consent_form_payload":
                    zzchVar.zza = jsonReader.nextString();
                    break;
                case "consent_form_base_url":
                    zzchVar.zzb = jsonReader.nextString();
                    break;
                case "error_message":
                    zzchVar.zzc = jsonReader.nextString();
                    break;
                case "request_info_keys":
                    zzchVar.zzd = new ArrayList();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        zzchVar.zzd.add(jsonReader.nextString());
                    }
                    jsonReader.endArray();
                    break;
                case "actions":
                    zzchVar.zze = new ArrayList();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        zzcg zzcgVar = new zzcg();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName = jsonReader.nextName();
                            int iHashCode = strNextName.hashCode();
                            if (iHashCode != -2105551094) {
                                if (iHashCode == 1583758243 && strNextName.equals("action_type")) {
                                    b3 = 0;
                                } else {
                                    b3 = -1;
                                }
                            } else if (strNextName.equals("args_json")) {
                                b3 = 1;
                            } else {
                                b3 = -1;
                            }
                            if (b3 == 0) {
                                String strNextString2 = jsonReader.nextString();
                                int iHashCode2 = strNextString2.hashCode();
                                if (iHashCode2 != 64208429) {
                                    if (iHashCode2 != 82862015) {
                                        if (iHashCode2 == 1856333582 && strNextString2.equals("UNKNOWN_ACTION_TYPE")) {
                                            b4 = 0;
                                        } else {
                                            b4 = -1;
                                        }
                                    } else if (strNextString2.equals("WRITE")) {
                                        b4 = 1;
                                    } else {
                                        b4 = -1;
                                    }
                                } else if (strNextString2.equals("CLEAR")) {
                                    b4 = 2;
                                } else {
                                    b4 = -1;
                                }
                                if (b4 == 0) {
                                    i3 = 1;
                                } else if (b4 == 1) {
                                    i3 = 2;
                                } else {
                                    if (b4 != 2) {
                                        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(strNextString2));
                                    }
                                    i3 = 3;
                                }
                                zzcgVar.zzb = i3;
                            } else if (b3 != 1) {
                                jsonReader.skipValue();
                            } else {
                                zzcgVar.zza = jsonReader.nextString();
                            }
                        }
                        jsonReader.endObject();
                        zzchVar.zze.add(zzcgVar);
                    }
                    jsonReader.endArray();
                    break;
                case "privacy_options_required":
                    String strNextString3 = jsonReader.nextString();
                    int iHashCode3 = strNextString3.hashCode();
                    if (iHashCode3 != -1888946261) {
                        if (iHashCode3 != 389487519) {
                            if (iHashCode3 == 433141802 && strNextString3.equals("UNKNOWN")) {
                            }
                        } else if (strNextString3.equals("REQUIRED")) {
                        }
                    } else if (strNextString3.equals("NOT_REQUIRED")) {
                    }
                    if (r6 == 0) {
                        i5 = 1;
                    } else if (r6 == 1) {
                        i5 = 2;
                    } else if (r6 != 2) {
                        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(strNextString3));
                    }
                    zzchVar.zzg = i5;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return zzchVar;
    }
}
