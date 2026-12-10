package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.C14170v8;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.impl.C24020c9;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfet {
    public final zzbye zzA;
    public final String zzB;
    public final JSONObject zzC;
    public final JSONObject zzD;
    public final String zzE;
    public final String zzF;
    public final String zzG;
    public final String zzH;
    public final String zzI;
    public final boolean zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final int zzQ;
    public final int zzR;
    public final boolean zzS;
    public final boolean zzT;
    public final String zzU;
    public final zzffr zzV;
    public final boolean zzW;
    public final boolean zzX;
    public final int zzY;
    public final String zzZ;
    public final List zza;
    public final int zzaa;
    public final String zzab;
    public final boolean zzac;
    public final zzbtm zzad;

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzu zzae;
    public final String zzaf;
    public final boolean zzag;
    public final JSONObject zzah;
    public final boolean zzai;
    public final JSONObject zzaj;
    public final boolean zzak;

    @Nullable
    public final String zzal;
    public final boolean zzam;
    public final String zzan;
    public final String zzao;
    public final String zzap;
    public final boolean zzaq;
    public final boolean zzar;
    public final int zzas;
    public final String zzat;
    public final List zzau;
    public final boolean zzav;
    public final Map zzaw;
    public final int zzb;
    public final List zzc;
    public final List zzd;
    public final int zze;
    public final List zzf;
    public final List zzg;
    public final List zzh;
    public final List zzi;
    public final String zzj;
    public final String zzk;

    @Nullable
    public final zzbwv zzl;
    public final List zzm;
    public final List zzn;
    public final List zzo;
    public final List zzp;
    public final int zzq;
    public final List zzr;

    @Nullable
    public final zzfey zzs;
    public final List zzt;
    public final List zzu;
    public final JSONObject zzv;
    public final String zzw;
    public final String zzx;
    public final String zzy;
    public final String zzz;

    /* JADX WARN: Code duplicated, block: B:243:0x066b A[PHI: r22 r81
      0x066b: PHI (r22v83 java.util.List) = 
      (r22v5 java.util.List)
      (r22v6 java.util.List)
      (r22v7 java.util.List)
      (r22v8 java.util.List)
      (r22v9 java.util.List)
      (r22v10 java.util.List)
      (r22v11 java.util.List)
      (r22v12 java.util.List)
      (r22v13 java.util.List)
      (r22v14 java.util.List)
      (r22v15 java.util.List)
      (r22v16 java.util.List)
      (r22v17 java.util.List)
      (r22v18 java.util.List)
      (r22v19 java.util.List)
      (r22v20 java.util.List)
      (r22v21 java.util.List)
      (r22v22 java.util.List)
      (r22v23 java.util.List)
      (r22v24 java.util.List)
      (r22v25 java.util.List)
      (r22v26 java.util.List)
      (r22v27 java.util.List)
      (r22v28 java.util.List)
      (r22v29 java.util.List)
      (r22v30 java.util.List)
      (r22v31 java.util.List)
      (r22v32 java.util.List)
      (r22v33 java.util.List)
      (r22v34 java.util.List)
      (r22v35 java.util.List)
      (r22v36 java.util.List)
      (r22v37 java.util.List)
      (r22v38 java.util.List)
      (r22v39 java.util.List)
      (r22v40 java.util.List)
      (r22v41 java.util.List)
      (r22v42 java.util.List)
      (r22v43 java.util.List)
      (r22v44 java.util.List)
      (r22v45 java.util.List)
      (r22v46 java.util.List)
      (r22v47 java.util.List)
      (r22v48 java.util.List)
      (r22v49 java.util.List)
      (r22v50 java.util.List)
      (r22v51 java.util.List)
      (r22v52 java.util.List)
      (r22v53 java.util.List)
      (r22v54 java.util.List)
      (r22v55 java.util.List)
      (r22v56 java.util.List)
      (r22v57 java.util.List)
      (r22v58 java.util.List)
      (r22v59 java.util.List)
      (r22v60 java.util.List)
      (r22v61 java.util.List)
      (r22v62 java.util.List)
      (r22v63 java.util.List)
      (r22v64 java.util.List)
      (r22v65 java.util.List)
      (r22v66 java.util.List)
      (r22v67 java.util.List)
      (r22v68 java.util.List)
      (r22v69 java.util.List)
      (r22v70 java.util.List)
      (r22v71 java.util.List)
      (r22v72 java.util.List)
      (r22v73 java.util.List)
      (r22v74 java.util.List)
      (r22v75 java.util.List)
      (r22v76 java.util.List)
      (r22v77 java.util.List)
      (r22v78 java.util.List)
      (r22v79 java.util.List)
      (r22v80 java.util.List)
      (r22v81 java.util.List)
      (r22v84 java.util.List)
     binds: [B:241:0x0666, B:238:0x0655, B:235:0x0644, B:232:0x0633, B:229:0x0622, B:226:0x0611, B:223:0x05ff, B:220:0x05ed, B:217:0x05db, B:214:0x05c9, B:211:0x05b7, B:208:0x05a5, B:205:0x0593, B:202:0x0581, B:199:0x056f, B:196:0x055d, B:193:0x054b, B:190:0x0539, B:187:0x0527, B:184:0x0515, B:181:0x0503, B:178:0x04f1, B:175:0x04df, B:172:0x04cd, B:169:0x04bc, B:166:0x04aa, B:163:0x0498, B:160:0x0486, B:157:0x0474, B:154:0x0462, B:151:0x0450, B:148:0x043e, B:145:0x042d, B:142:0x041b, B:139:0x0409, B:136:0x03f8, B:133:0x03e6, B:130:0x03d4, B:127:0x03c2, B:124:0x03b0, B:121:0x039e, B:118:0x038c, B:115:0x037a, B:112:0x0368, B:109:0x0356, B:106:0x0344, B:103:0x0332, B:100:0x0320, B:97:0x030e, B:94:0x02fc, B:91:0x02ea, B:88:0x02d8, B:85:0x02c7, B:82:0x02b5, B:79:0x02a3, B:76:0x0291, B:73:0x027f, B:70:0x026d, B:67:0x025c, B:64:0x024a, B:61:0x0238, B:58:0x0226, B:55:0x0214, B:52:0x0202, B:49:0x01f0, B:46:0x01de, B:43:0x01cc, B:40:0x01ba, B:37:0x01a9, B:34:0x0197, B:31:0x0186, B:28:0x0174, B:25:0x0163, B:22:0x0151, B:19:0x013f, B:16:0x012d, B:13:0x011b, B:11:0x0109] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r81v79 java.util.List) = 
      (r81v1 java.util.List)
      (r81v2 java.util.List)
      (r81v3 java.util.List)
      (r81v4 java.util.List)
      (r81v5 java.util.List)
      (r81v6 java.util.List)
      (r81v7 java.util.List)
      (r81v8 java.util.List)
      (r81v9 java.util.List)
      (r81v10 java.util.List)
      (r81v11 java.util.List)
      (r81v12 java.util.List)
      (r81v13 java.util.List)
      (r81v14 java.util.List)
      (r81v15 java.util.List)
      (r81v16 java.util.List)
      (r81v17 java.util.List)
      (r81v18 java.util.List)
      (r81v19 java.util.List)
      (r81v20 java.util.List)
      (r81v21 java.util.List)
      (r81v22 java.util.List)
      (r81v23 java.util.List)
      (r81v24 java.util.List)
      (r81v25 java.util.List)
      (r81v26 java.util.List)
      (r81v27 java.util.List)
      (r81v28 java.util.List)
      (r81v29 java.util.List)
      (r81v30 java.util.List)
      (r81v31 java.util.List)
      (r81v32 java.util.List)
      (r81v33 java.util.List)
      (r81v34 java.util.List)
      (r81v35 java.util.List)
      (r81v36 java.util.List)
      (r81v37 java.util.List)
      (r81v38 java.util.List)
      (r81v39 java.util.List)
      (r81v40 java.util.List)
      (r81v41 java.util.List)
      (r81v42 java.util.List)
      (r81v43 java.util.List)
      (r81v44 java.util.List)
      (r81v45 java.util.List)
      (r81v46 java.util.List)
      (r81v47 java.util.List)
      (r81v48 java.util.List)
      (r81v49 java.util.List)
      (r81v50 java.util.List)
      (r81v51 java.util.List)
      (r81v52 java.util.List)
      (r81v53 java.util.List)
      (r81v54 java.util.List)
      (r81v55 java.util.List)
      (r81v56 java.util.List)
      (r81v57 java.util.List)
      (r81v58 java.util.List)
      (r81v59 java.util.List)
      (r81v60 java.util.List)
      (r81v61 java.util.List)
      (r81v62 java.util.List)
      (r81v63 java.util.List)
      (r81v64 java.util.List)
      (r81v65 java.util.List)
      (r81v66 java.util.List)
      (r81v67 java.util.List)
      (r81v68 java.util.List)
      (r81v69 java.util.List)
      (r81v70 java.util.List)
      (r81v71 java.util.List)
      (r81v72 java.util.List)
      (r81v73 java.util.List)
      (r81v74 java.util.List)
      (r81v75 java.util.List)
      (r81v76 java.util.List)
      (r81v77 java.util.List)
      (r81v80 java.util.List)
     binds: [B:241:0x0666, B:238:0x0655, B:235:0x0644, B:232:0x0633, B:229:0x0622, B:226:0x0611, B:223:0x05ff, B:220:0x05ed, B:217:0x05db, B:214:0x05c9, B:211:0x05b7, B:208:0x05a5, B:205:0x0593, B:202:0x0581, B:199:0x056f, B:196:0x055d, B:193:0x054b, B:190:0x0539, B:187:0x0527, B:184:0x0515, B:181:0x0503, B:178:0x04f1, B:175:0x04df, B:172:0x04cd, B:169:0x04bc, B:166:0x04aa, B:163:0x0498, B:160:0x0486, B:157:0x0474, B:154:0x0462, B:151:0x0450, B:148:0x043e, B:145:0x042d, B:142:0x041b, B:139:0x0409, B:136:0x03f8, B:133:0x03e6, B:130:0x03d4, B:127:0x03c2, B:124:0x03b0, B:121:0x039e, B:118:0x038c, B:115:0x037a, B:112:0x0368, B:109:0x0356, B:106:0x0344, B:103:0x0332, B:100:0x0320, B:97:0x030e, B:94:0x02fc, B:91:0x02ea, B:88:0x02d8, B:85:0x02c7, B:82:0x02b5, B:79:0x02a3, B:76:0x0291, B:73:0x027f, B:70:0x026d, B:67:0x025c, B:64:0x024a, B:61:0x0238, B:58:0x0226, B:55:0x0214, B:52:0x0202, B:49:0x01f0, B:46:0x01de, B:43:0x01cc, B:40:0x01ba, B:37:0x01a9, B:34:0x0197, B:31:0x0186, B:28:0x0174, B:25:0x0163, B:22:0x0151, B:19:0x013f, B:16:0x012d, B:13:0x011b, B:11:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    zzfet(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        List list;
        List list2;
        byte b3;
        List listEmptyList = Collections.emptyList();
        List listEmptyList2 = Collections.emptyList();
        List listEmptyList3 = Collections.emptyList();
        List listEmptyList4 = Collections.emptyList();
        List listEmptyList5 = Collections.emptyList();
        List listEmptyList6 = Collections.emptyList();
        List listEmptyList7 = Collections.emptyList();
        List listEmptyList8 = Collections.emptyList();
        List listEmptyList9 = Collections.emptyList();
        List listEmptyList10 = Collections.emptyList();
        List listEmptyList11 = Collections.emptyList();
        List listEmptyList12 = Collections.emptyList();
        List listEmptyList13 = Collections.emptyList();
        List listEmptyList14 = Collections.emptyList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        zzfzo.zzn();
        zzfzo zzfzoVarZzn = zzfzo.zzn();
        HashMap map = new HashMap();
        jsonReader.beginObject();
        JSONObject jSONObjectZzi = jSONObject2;
        JSONObject jSONObjectZzi2 = jSONObject3;
        JSONObject jSONObjectZzi3 = jSONObject4;
        JSONObject jSONObjectZzi4 = jSONObject5;
        JSONObject jSONObjectZzi5 = jSONObject6;
        List listZzd = zzfzoVarZzn;
        Map mapZze = map;
        String strNextString = "";
        String strNextString2 = strNextString;
        String strNextString3 = strNextString2;
        String string = strNextString3;
        String strNextString4 = string;
        String strNextString5 = strNextString4;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        String strNextString12 = strNextString11;
        String strNextString13 = strNextString12;
        String strNextString14 = strNextString13;
        String strNextString15 = strNextString14;
        String strNextString16 = strNextString15;
        String strNextString17 = strNextString16;
        zzfey zzfeyVar = null;
        zzbye zzbyeVarZza = null;
        zzbtm zzbtmVarZza = null;
        com.google.android.gms.ads.internal.client.zzu zzuVarZza = null;
        String strNextString18 = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        int iZzd = -1;
        int iNextInt2 = 0;
        boolean zNextBoolean8 = false;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        int iNextInt3 = 0;
        int iNextInt4 = -1;
        boolean zNextBoolean11 = false;
        boolean zNextBoolean12 = false;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        boolean zNextBoolean17 = false;
        boolean zNextBoolean18 = false;
        int iNextInt5 = 0;
        boolean zNextBoolean19 = false;
        List listZzd2 = listEmptyList11;
        List listZza = listEmptyList12;
        List listZzd3 = listEmptyList13;
        List listZza2 = listEmptyList14;
        JSONObject jSONObjectZzi6 = jSONObject;
        String strNextString19 = strNextString17;
        String strNextString20 = strNextString19;
        zzbwv zzbwvVarZza = null;
        int iZzb = 0;
        int iZzc = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str = strNextName == null ? "" : strNextName;
            switch (str.hashCode()) {
                case -2138196627:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_source_instance_name")) {
                        b3 = -1;
                    } else {
                        b3 = 59;
                    }
                    break;
                case -1980587809:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("debug_signals")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52483FS;
                    }
                    break;
                case -1965512151:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("omid_settings")) {
                        b3 = -1;
                    } else {
                        b3 = 41;
                    }
                    break;
                case -1871425831:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("recursive_server_response_data")) {
                        b3 = -1;
                    } else {
                        b3 = 69;
                    }
                    break;
                case -1843156475:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_consent")) {
                        b3 = -1;
                    } else {
                        b3 = 71;
                    }
                    break;
                case -1812055556:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("play_prewarm_options")) {
                        b3 = -1;
                    } else {
                        b3 = 49;
                    }
                    break;
                case -1785028569:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("parallel_key")) {
                        b3 = -1;
                    } else {
                        b3 = 73;
                    }
                    break;
                case -1776946669:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_source_name")) {
                        b3 = -1;
                    } else {
                        b3 = 57;
                    }
                    break;
                case -1662989631:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_interscroller")) {
                        b3 = -1;
                    } else {
                        b3 = 53;
                    }
                    break;
                case -1620470467:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("backend_query_id")) {
                        b3 = -1;
                    } else {
                        b3 = 47;
                    }
                    break;
                case -1550155393:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("nofill_urls")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case -1440104884:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_custom_close_blocked")) {
                        b3 = -1;
                    } else {
                        b3 = 35;
                    }
                    break;
                case -1439500848:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("orientation")) {
                        b3 = -1;
                    } else {
                        b3 = 37;
                    }
                    break;
                case -1428969291:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("enable_omid")) {
                        b3 = -1;
                    } else {
                        b3 = 39;
                    }
                    break;
                case -1406227629:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("buffer_click_url_as_ready_to_ping")) {
                        b3 = -1;
                    } else {
                        b3 = 67;
                    }
                    break;
                case -1403779768:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("showable_impression_type")) {
                        b3 = -1;
                    } else {
                        b3 = 44;
                    }
                    break;
                case -1375413093:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_cover")) {
                        b3 = -1;
                    } else {
                        b3 = 54;
                    }
                    break;
                case -1360811658:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_sizes")) {
                        b3 = -1;
                    } else {
                        b3 = 19;
                    }
                    break;
                case -1306015996:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("adapters")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC4;
                    }
                    break;
                case -1303332046:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("test_mode_enabled")) {
                        b3 = -1;
                    } else {
                        b3 = 34;
                    }
                    break;
                case -1289032093:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("extras")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52484GS;
                    }
                    break;
                case -1240082064:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_event_value")) {
                        b3 = -1;
                    } else {
                        b3 = 51;
                    }
                    break;
                case -1234181075:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("allow_pub_rendered_attribution")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52488RS;
                    }
                    break;
                case -1168140544:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("presentation_error_urls")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case -1152230954:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_type")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case -1146534047:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_scroll_aware")) {
                        b3 = -1;
                    } else {
                        b3 = 43;
                    }
                    break;
                case -1115838944:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("fill_urls")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case -1081936678:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("allocation_id")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.NAK;
                    }
                    break;
                case -1078050970:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("video_complete_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case -1051269058:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("active_view")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52481EM;
                    }
                    break;
                case -982608540:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("valid_from_timestamp")) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case -972056451:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_source_instance_id")) {
                        b3 = -1;
                    } else {
                        b3 = 60;
                    }
                    break;
                case -776859333:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("click_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case -570101180:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("late_load_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 74;
                    }
                    break;
                case -544216775:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("safe_browsing")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SUB;
                    }
                    break;
                case -437057161:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("imp_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case -404433734:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("rtb_native_required_assets")) {
                        b3 = -1;
                    } else {
                        b3 = 62;
                    }
                    break;
                case -404326515:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("render_timeout_ms")) {
                        b3 = -1;
                    } else {
                        b3 = 38;
                    }
                    break;
                case -397704715:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_close_time_ms")) {
                        b3 = -1;
                    } else {
                        b3 = 45;
                    }
                    break;
                case -388807511:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("content_url")) {
                        b3 = -1;
                    } else {
                        b3 = 64;
                    }
                    break;
                case -369773488:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_close_button_enabled")) {
                        b3 = -1;
                    } else {
                        b3 = 50;
                    }
                    break;
                case -213449460:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("force_disable_hardware_acceleration")) {
                        b3 = -1;
                    } else {
                        b3 = 65;
                    }
                    break;
                case -213424028:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals(MBridgeConstans.EXTRA_KEY_WM)) {
                        b3 = -1;
                    } else {
                        b3 = 46;
                    }
                    break;
                case -180214626:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("native_required_asset_viewability")) {
                        b3 = -1;
                    } else {
                        b3 = Utf8.REPLACEMENT_BYTE;
                    }
                    break;
                case -154616268:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_offline_ad")) {
                        b3 = -1;
                    } else {
                        b3 = 61;
                    }
                    break;
                case -29338502:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("allow_custom_click_gesture")) {
                        b3 = -1;
                    } else {
                        b3 = 32;
                    }
                    break;
                case 3107:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 3355:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("id")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ETB;
                    }
                    break;
                case 3076010:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("data")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SYN;
                    }
                    break;
                case 37109963:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals(CommonUrlParts.REQUEST_ID)) {
                        b3 = -1;
                    } else {
                        b3 = 68;
                    }
                    break;
                case 63195984:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("render_test_label")) {
                        b3 = -1;
                    } else {
                        b3 = 33;
                    }
                    break;
                case 107433883:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("qdata")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.CAN;
                    }
                    break;
                case 230323073:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_load_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 418392395:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_closable_area_disabled")) {
                        b3 = -1;
                    } else {
                        b3 = 36;
                    }
                    break;
                case 542250332:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("consent_form_action_identifier")) {
                        b3 = -1;
                    } else {
                        b3 = 72;
                    }
                    break;
                case 549176928:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("presentation_error_timeout_ms")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 597473788:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("debug_dialog_string")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ESC;
                    }
                    break;
                case 754887508:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("container_sizes")) {
                        b3 = -1;
                    } else {
                        b3 = 17;
                    }
                    break;
                case 791122864:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("impression_type")) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 805095541:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("analytics_event_name_to_parameters_map")) {
                        b3 = -1;
                    } else {
                        b3 = 76;
                    }
                    break;
                case 1010584092:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER)) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case 1100650276:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("rewards")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 1141602460:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("adapter_response_info_key")) {
                        b3 = -1;
                    } else {
                        b3 = 56;
                    }
                    break;
                case 1186014765:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("cache_hit_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 66;
                    }
                    break;
                case 1321720943:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("allow_pub_owned_ad_view")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52492US;
                    }
                    break;
                case 1422388341:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_collapsible")) {
                        b3 = -1;
                    } else {
                        b3 = 70;
                    }
                    break;
                case 1437255331:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals(CampaignEx.JSON_KEY_AD_SOURCE_ID)) {
                        b3 = -1;
                    } else {
                        b3 = 58;
                    }
                    break;
                case 1637553475:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("bid_response")) {
                        b3 = -1;
                    } else {
                        b3 = 40;
                    }
                    break;
                case 1638957285:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("video_start_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 6;
                    }
                    break;
                case 1686319423:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("ad_network_class_name")) {
                        b3 = -1;
                    } else {
                        b3 = 55;
                    }
                    break;
                case 1688341040:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("video_reward_urls")) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case 1799285870:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("use_third_party_container_height")) {
                        b3 = -1;
                    } else {
                        b3 = 48;
                    }
                    break;
                case 1839650832:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("renderers")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 1875425491:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("is_analytics_logging_enabled")) {
                        b3 = -1;
                    } else {
                        b3 = 42;
                    }
                    break;
                case 2068142375:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("rule_line_external_id")) {
                        b3 = -1;
                    } else {
                        b3 = 52;
                    }
                    break;
                case 2072888499:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    if (!str.equals("manual_tracking_urls")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 2075506442:
                    list2 = listEmptyList10;
                    list = listEmptyList9;
                    if (!str.equals("render_serially")) {
                        b3 = -1;
                    } else {
                        b3 = 75;
                    }
                    break;
                default:
                    list = listEmptyList9;
                    list2 = listEmptyList10;
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    listEmptyList = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 1:
                    iZzb = zzb(jsonReader.nextString());
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 2:
                    listEmptyList2 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 3:
                    listEmptyList3 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 4:
                    listEmptyList4 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 5:
                    iZzc = zzc(jsonReader.nextInt());
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 6:
                    listEmptyList5 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 7:
                    listEmptyList6 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 8:
                    listEmptyList7 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 9:
                    strNextString20 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 10:
                    strNextString19 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 11:
                    zzbwvVarZza = zzbwv.zza(com.google.android.gms.ads.internal.util.zzbr.zzf(jsonReader));
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 12:
                    listEmptyList8 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 13:
                    listEmptyList9 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    break;
                case 14:
                    listEmptyList10 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList9 = list;
                    break;
                case 15:
                    listZzd2 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 16:
                    iNextInt = jsonReader.nextInt();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 17:
                    listZza = zzfeu.zza(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 18:
                    zzfeyVar = new zzfey(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 19:
                    listZza2 = zzfeu.zza(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 20:
                    listZzd3 = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 22:
                    jSONObjectZzi6 = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 23:
                    strNextString2 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 24:
                    strNextString3 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 25:
                    string = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader).toString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 26:
                    zzbyeVarZza = zzbye.zza(com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader));
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 27:
                    strNextString4 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    jSONObjectZzi = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 29:
                    jSONObjectZzi2 = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 30:
                    zNextBoolean = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    zNextBoolean2 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 32:
                    zNextBoolean3 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 33:
                    zNextBoolean4 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    zNextBoolean5 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case C24020c9.f164483J /* 35 */:
                    zNextBoolean6 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 36:
                    zNextBoolean7 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 37:
                    iZzd = zzd(jsonReader.nextString());
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case C24020c9.f164484K /* 38 */:
                    iNextInt2 = jsonReader.nextInt();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    zNextBoolean8 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 40:
                    strNextString5 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 41:
                    jSONObjectZzi3 = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 42:
                    zNextBoolean9 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 43:
                    zNextBoolean10 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 44:
                    iNextInt3 = jsonReader.nextInt();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 45:
                    iNextInt4 = jsonReader.nextInt();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 46:
                    strNextString6 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 47:
                    strNextString7 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 48:
                    zNextBoolean11 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 49:
                    zzbtmVarZza = zzbtm.zza(com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader));
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 50:
                    jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    zzuVarZza = com.google.android.gms.ads.internal.client.zzu.zza(com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader));
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    strNextString8 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    zNextBoolean12 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    jSONObjectZzi4 = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    strNextString9 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    strNextString16 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    if (((Boolean) zzbcn.zzgE.zzj()).booleanValue()) {
                        strNextString10 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 58:
                    if (((Boolean) zzbcn.zzgE.zzj()).booleanValue()) {
                        strNextString11 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 59:
                    if (((Boolean) zzbcn.zzgE.zzj()).booleanValue()) {
                        strNextString12 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (((Boolean) zzbcn.zzgE.zzj()).booleanValue()) {
                        strNextString13 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 61:
                    zNextBoolean13 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    jSONObjectZzi5 = com.google.android.gms.ads.internal.util.zzbr.zzi(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 63:
                    zNextBoolean14 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 64:
                    strNextString18 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    zNextBoolean15 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 66:
                    com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 67:
                    zNextBoolean16 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 68:
                    strNextString14 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 69:
                    strNextString15 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                    zNextBoolean17 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                    zNextBoolean18 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    iNextInt5 = jsonReader.nextInt();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                    strNextString17 = jsonReader.nextString();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    listZzd = com.google.android.gms.ads.internal.util.zzbr.zzd(jsonReader);
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 75:
                    zNextBoolean19 = jsonReader.nextBoolean();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                case 76:
                    if (((Boolean) zzbcn.zzaj.zzj()).booleanValue()) {
                        mapZze = com.google.android.gms.ads.internal.util.zzbr.zze(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
                default:
                    jsonReader.skipValue();
                    listEmptyList10 = list2;
                    listEmptyList9 = list;
                    break;
            }
        }
        jsonReader.endObject();
        this.zza = listEmptyList;
        this.zzb = iZzb;
        this.zzc = listEmptyList2;
        this.zzd = listEmptyList3;
        this.zzf = listEmptyList4;
        this.zze = iZzc;
        this.zzg = listEmptyList5;
        this.zzh = listEmptyList6;
        this.zzi = listEmptyList7;
        this.zzj = strNextString20;
        this.zzk = strNextString19;
        this.zzl = zzbwvVarZza;
        this.zzm = listEmptyList8;
        this.zzn = listEmptyList9;
        this.zzo = listEmptyList10;
        this.zzp = listZzd2;
        this.zzq = iNextInt;
        this.zzr = listZza;
        this.zzs = zzfeyVar;
        this.zzt = listZzd3;
        this.zzu = listZza2;
        this.zzw = strNextString;
        this.zzv = jSONObjectZzi6;
        this.zzx = strNextString2;
        this.zzy = strNextString3;
        this.zzz = string;
        this.zzA = zzbyeVarZza;
        this.zzB = strNextString4;
        this.zzC = jSONObjectZzi;
        this.zzD = jSONObjectZzi2;
        this.zzJ = zNextBoolean;
        this.zzK = zNextBoolean2;
        this.zzL = zNextBoolean3;
        this.zzM = zNextBoolean4;
        this.zzN = zNextBoolean5;
        this.zzO = zNextBoolean6;
        this.zzP = zNextBoolean7;
        this.zzQ = iZzd;
        this.zzR = iNextInt2;
        this.zzT = zNextBoolean8;
        this.zzU = strNextString5;
        this.zzV = new zzffr(jSONObjectZzi3);
        this.zzW = zNextBoolean9;
        this.zzX = zNextBoolean10;
        this.zzY = iNextInt3;
        this.zzZ = strNextString6;
        this.zzaa = iNextInt4;
        this.zzab = strNextString7;
        this.zzac = zNextBoolean11;
        this.zzad = zzbtmVarZza;
        this.zzae = zzuVarZza;
        this.zzaf = strNextString8;
        this.zzag = zNextBoolean12;
        this.zzah = jSONObjectZzi4;
        this.zzE = strNextString9;
        this.zzF = strNextString10;
        this.zzG = strNextString11;
        this.zzH = strNextString12;
        this.zzI = strNextString13;
        this.zzai = zNextBoolean13;
        this.zzaj = jSONObjectZzi5;
        this.zzak = zNextBoolean14;
        this.zzal = strNextString18;
        this.zzam = zNextBoolean15;
        this.zzS = zNextBoolean16;
        this.zzan = strNextString14;
        this.zzao = strNextString15;
        this.zzap = strNextString16;
        this.zzaq = zNextBoolean17;
        this.zzar = zNextBoolean18;
        this.zzas = iNextInt5;
        this.zzau = listZzd;
        this.zzat = strNextString17;
        this.zzav = zNextBoolean19;
        this.zzaw = mapZze;
    }

    public static String zza(int i3) {
        switch (i3) {
            case 1:
                return C13775l.f101742a;
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    private static int zzb(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if ("interstitial".equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if ("native".equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str)) {
            return 6;
        }
        return "rewarded_interstitial".equals(str) ? 7 : 0;
    }

    private static int zzc(int i3) {
        if (i3 == 0 || i3 == 1 || i3 == 3) {
            return i3;
        }
        return 0;
    }

    private static final int zzd(String str) {
        if (C14170v8.h.f104129C.equalsIgnoreCase(str)) {
            return 6;
        }
        return C14170v8.h.f104131D.equalsIgnoreCase(str) ? 7 : -1;
    }
}
