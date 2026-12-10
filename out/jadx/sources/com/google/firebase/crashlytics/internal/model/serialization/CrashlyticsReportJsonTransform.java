package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.Base64;
import android.util.JsonReader;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class CrashlyticsReportJsonTransform {

    /* JADX INFO: renamed from: a */
    private static final DataEncoder f89826a = new JsonDataEncoderBuilder().m84971i(AutoCrashlyticsReportEncoder.f89399a).m84972j(true).m84970h();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    interface ObjectParser<T> {
        /* JADX INFO: renamed from: a */
        Object mo83537a(JsonReader jsonReader);
    }

    /* JADX INFO: renamed from: A */
    private static CrashlyticsReport.Session.Event.RolloutsState m83498A(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.RolloutsState.Builder builderM83490a = CrashlyticsReport.Session.Event.RolloutsState.m83490a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("assignments")) {
                builderM83490a.mo83419b(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.f
                    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                    /* JADX INFO: renamed from: a */
                    public final Object mo83537a(JsonReader jsonReader2) {
                        return CrashlyticsReportJsonTransform.m83532z(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83490a.mo83418a();
    }

    /* JADX INFO: renamed from: B */
    private static CrashlyticsReport.Session.Event.Application.Execution.Signal m83499B(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder builderM83482a = CrashlyticsReport.Session.Event.Application.Execution.Signal.m83482a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "address":
                    builderM83482a.mo83357b(jsonReader.nextLong());
                    break;
                case "code":
                    builderM83482a.mo83358c(jsonReader.nextString());
                    break;
                case "name":
                    builderM83482a.mo83359d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83482a.mo83356a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static CrashlyticsReport.Session.Event.Application.Execution.Thread m83500C(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder builderM83483a = CrashlyticsReport.Session.Event.Application.Execution.Thread.m83483a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    builderM83483a.mo83364b(m83520n(jsonReader, new C11859i()));
                    break;
                case "name":
                    builderM83483a.mo83366d(jsonReader.nextString());
                    break;
                case "importance":
                    builderM83483a.mo83365c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83483a.mo83363a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static CrashlyticsReport.FilesPayload.File m83501D(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.FilesPayload.File.Builder builderM83466a = CrashlyticsReport.FilesPayload.File.m83466a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("filename")) {
                builderM83466a.mo83231c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                builderM83466a.mo83230b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83466a.mo83229a();
    }

    /* JADX INFO: renamed from: E */
    private static CrashlyticsReport.FilesPayload m83502E(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.FilesPayload.Builder builderM83465a = CrashlyticsReport.FilesPayload.m83465a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("files")) {
                builderM83465a.mo83225b(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.e
                    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                    /* JADX INFO: renamed from: a */
                    public final Object mo83537a(JsonReader jsonReader2) {
                        return CrashlyticsReportJsonTransform.m83501D(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                builderM83465a.mo83226c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83465a.mo83224a();
    }

    /* JADX INFO: renamed from: F */
    private static CrashlyticsReport.Session.OperatingSystem m83503F(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.OperatingSystem.Builder builderM83491a = CrashlyticsReport.Session.OperatingSystem.m83491a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildVersion":
                    builderM83491a.mo83425b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    builderM83491a.mo83426c(jsonReader.nextBoolean());
                    break;
                case "version":
                    builderM83491a.mo83428e(jsonReader.nextString());
                    break;
                case "platform":
                    builderM83491a.mo83427d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83491a.mo83424a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static CrashlyticsReport.Session.Event.Application.ProcessDetails m83504G(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder builderM83485a = CrashlyticsReport.Session.Event.Application.ProcessDetails.m83485a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "pid":
                    builderM83485a.mo83385d(jsonReader.nextInt());
                    break;
                case "processName":
                    builderM83485a.mo83386e(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    builderM83485a.mo83383b(jsonReader.nextBoolean());
                    break;
                case "importance":
                    builderM83485a.mo83384c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83485a.mo83382a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: H */
    private static CrashlyticsReport m83505H(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Builder builderM83454b = CrashlyticsReport.m83454b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b3 = -1;
            switch (strNextName.hashCode()) {
                case -2118372775:
                    if (strNextName.equals("ndkPayload")) {
                        b3 = 0;
                    }
                    break;
                case -1962630338:
                    if (strNextName.equals("sdkVersion")) {
                        b3 = 1;
                    }
                    break;
                case -1907185581:
                    if (strNextName.equals("appQualitySessionId")) {
                        b3 = 2;
                    }
                    break;
                case -1375141843:
                    if (strNextName.equals("appExitInfo")) {
                        b3 = 3;
                    }
                    break;
                case -911706486:
                    if (strNextName.equals("buildVersion")) {
                        b3 = 4;
                    }
                    break;
                case -401988390:
                    if (strNextName.equals("firebaseAuthenticationToken")) {
                        b3 = 5;
                    }
                    break;
                case 344431858:
                    if (strNextName.equals("gmpAppId")) {
                        b3 = 6;
                    }
                    break;
                case 719853845:
                    if (strNextName.equals("installationUuid")) {
                        b3 = 7;
                    }
                    break;
                case 1047652060:
                    if (strNextName.equals("firebaseInstallationId")) {
                        b3 = 8;
                    }
                    break;
                case 1874684019:
                    if (strNextName.equals(C12918ad.f95385A)) {
                        b3 = 9;
                    }
                    break;
                case 1975623094:
                    if (strNextName.equals("displayVersion")) {
                        b3 = 10;
                    }
                    break;
                case 1984987798:
                    if (strNextName.equals("session")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    builderM83454b.mo83187j(m83502E(jsonReader));
                    break;
                case 1:
                    builderM83454b.mo83189l(jsonReader.nextString());
                    break;
                case 2:
                    builderM83454b.mo83180c(jsonReader.nextString());
                    break;
                case 3:
                    builderM83454b.mo83179b(m83519m(jsonReader));
                    break;
                case 4:
                    builderM83454b.mo83181d(jsonReader.nextString());
                    break;
                case 5:
                    builderM83454b.mo83183f(jsonReader.nextString());
                    break;
                case 6:
                    builderM83454b.mo83185h(jsonReader.nextString());
                    break;
                case 7:
                    builderM83454b.mo83186i(jsonReader.nextString());
                    break;
                case 8:
                    builderM83454b.mo83184g(jsonReader.nextString());
                    break;
                case 9:
                    builderM83454b.mo83188k(jsonReader.nextInt());
                    break;
                case 10:
                    builderM83454b.mo83182e(jsonReader.nextString());
                    break;
                case 11:
                    builderM83454b.mo83190m(m83507J(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83454b.mo83178a();
    }

    /* JADX INFO: renamed from: I */
    private static CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant m83506I(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder builderM83489a = CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.m83489a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("variantId")) {
                builderM83489a.mo83416c(jsonReader.nextString());
            } else if (strNextName.equals("rolloutId")) {
                builderM83489a.mo83415b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83489a.mo83414a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: J */
    private static CrashlyticsReport.Session m83507J(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Builder builderM83467a = CrashlyticsReport.Session.m83467a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b3 = -1;
            switch (strNextName.hashCode()) {
                case -2128794476:
                    if (strNextName.equals("startedAt")) {
                        b3 = 0;
                    }
                    break;
                case -1907185581:
                    if (strNextName.equals("appQualitySessionId")) {
                        b3 = 1;
                    }
                    break;
                case -1618432855:
                    if (strNextName.equals("identifier")) {
                        b3 = 2;
                    }
                    break;
                case -1606742899:
                    if (strNextName.equals("endedAt")) {
                        b3 = 3;
                    }
                    break;
                case -1335157162:
                    if (strNextName.equals(C14170v8.h.f104137G)) {
                        b3 = 4;
                    }
                    break;
                case -1291329255:
                    if (strNextName.equals("events")) {
                        b3 = 5;
                    }
                    break;
                case 3556:
                    if (strNextName.equals(C12918ad.f95495y)) {
                        b3 = 6;
                    }
                    break;
                case 96801:
                    if (strNextName.equals(MBridgeConstans.DYNAMIC_VIEW_WX_APP)) {
                        b3 = 7;
                    }
                    break;
                case 3599307:
                    if (strNextName.equals("user")) {
                        b3 = 8;
                    }
                    break;
                case 286956243:
                    if (strNextName.equals("generator")) {
                        b3 = 9;
                    }
                    break;
                case 1025385094:
                    if (strNextName.equals("crashed")) {
                        b3 = 10;
                    }
                    break;
                case 2047016109:
                    if (strNextName.equals("generatorType")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    builderM83467a.mo83256m(jsonReader.nextLong());
                    break;
                case 1:
                    builderM83467a.mo83247c(jsonReader.nextString());
                    break;
                case 2:
                    builderM83467a.m83473k(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case 3:
                    builderM83467a.mo83250f(Long.valueOf(jsonReader.nextLong()));
                    break;
                case 4:
                    builderM83467a.mo83249e(m83523q(jsonReader));
                    break;
                case 5:
                    builderM83467a.mo83251g(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.d
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83524r(jsonReader2);
                        }
                    }));
                    break;
                case 6:
                    builderM83467a.mo83255l(m83503F(jsonReader));
                    break;
                case 7:
                    builderM83467a.mo83246b(m83518l(jsonReader));
                    break;
                case 8:
                    builderM83467a.mo83257n(m83508K(jsonReader));
                    break;
                case 9:
                    builderM83467a.mo83252h(jsonReader.nextString());
                    break;
                case 10:
                    builderM83467a.mo83248d(jsonReader.nextBoolean());
                    break;
                case 11:
                    builderM83467a.mo83253i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83467a.mo83245a();
    }

    /* JADX INFO: renamed from: K */
    private static CrashlyticsReport.Session.User m83508K(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.User.Builder builderM83492a = CrashlyticsReport.Session.User.m83492a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                builderM83492a.mo83431b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83492a.mo83430a();
    }

    /* JADX INFO: renamed from: l */
    private static CrashlyticsReport.Session.Application m83518l(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Application.Builder builderM83472a = CrashlyticsReport.Session.Application.m83472a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "identifier":
                    builderM83472a.mo83269e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    builderM83472a.mo83266b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    builderM83472a.mo83267c(jsonReader.nextString());
                    break;
                case "version":
                    builderM83472a.mo83271g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    builderM83472a.mo83270f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    builderM83472a.mo83268d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83472a.mo83265a();
    }

    /* JADX INFO: renamed from: m */
    private static CrashlyticsReport.ApplicationExitInfo m83519m(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.ApplicationExitInfo.Builder builderM83462a = CrashlyticsReport.ApplicationExitInfo.m83462a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    builderM83462a.mo83201b(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.a
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83521o(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    builderM83462a.mo83203d(jsonReader.nextInt());
                    break;
                case "pss":
                    builderM83462a.mo83205f(jsonReader.nextLong());
                    break;
                case "rss":
                    builderM83462a.mo83207h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    builderM83462a.mo83208i(jsonReader.nextLong());
                    break;
                case "processName":
                    builderM83462a.mo83204e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    builderM83462a.mo83206g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    builderM83462a.mo83209j(jsonReader.nextString());
                    break;
                case "importance":
                    builderM83462a.mo83202c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83462a.mo83200a();
    }

    /* JADX INFO: renamed from: n */
    private static List m83520n(JsonReader jsonReader, ObjectParser objectParser) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(objectParser.mo83537a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch m83521o(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder builderM83463a = CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.m83463a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "libraryName":
                    builderM83463a.mo83216d(jsonReader.nextString());
                    break;
                case "arch":
                    builderM83463a.mo83214b(jsonReader.nextString());
                    break;
                case "buildId":
                    builderM83463a.mo83215c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83463a.mo83213a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static CrashlyticsReport.CustomAttribute m83522p(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.CustomAttribute.Builder builderM83464a = CrashlyticsReport.CustomAttribute.m83464a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals(C14170v8.h.f104159W)) {
                builderM83464a.mo83220b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                builderM83464a.mo83221c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83464a.mo83219a();
    }

    /* JADX INFO: renamed from: q */
    private static CrashlyticsReport.Session.Device m83523q(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Device.Builder builderM83474a = CrashlyticsReport.Session.Device.m83474a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "simulator":
                    builderM83474a.mo83290i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    builderM83474a.mo83286e(jsonReader.nextString());
                    break;
                case "ram":
                    builderM83474a.mo83289h(jsonReader.nextLong());
                    break;
                case "arch":
                    builderM83474a.mo83283b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    builderM83474a.mo83285d(jsonReader.nextLong());
                    break;
                case "cores":
                    builderM83474a.mo83284c(jsonReader.nextInt());
                    break;
                case "model":
                    builderM83474a.mo83287f(jsonReader.nextString());
                    break;
                case "state":
                    builderM83474a.mo83291j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    builderM83474a.mo83288g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83474a.mo83282a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static CrashlyticsReport.Session.Event m83524r(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Builder builderM83475a = CrashlyticsReport.Session.Event.m83475a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "device":
                    builderM83475a.mo83301c(m83527u(jsonReader));
                    break;
                case "rollouts":
                    builderM83475a.mo83303e(m83498A(jsonReader));
                    break;
                case "app":
                    builderM83475a.mo83300b(m83525s(jsonReader));
                    break;
                case "log":
                    builderM83475a.mo83302d(m83531y(jsonReader));
                    break;
                case "type":
                    builderM83475a.mo83305g(jsonReader.nextString());
                    break;
                case "timestamp":
                    builderM83475a.mo83304f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83475a.mo83299a();
    }

    /* JADX INFO: renamed from: s */
    private static CrashlyticsReport.Session.Event.Application m83525s(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Builder builderM83476a = CrashlyticsReport.Session.Event.Application.m83476a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "appProcessDetails":
                    builderM83476a.mo83315b(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.c
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83504G(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    builderM83476a.mo83316c(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    builderM83476a.mo83319f(m83528v(jsonReader));
                    break;
                case "internalKeys":
                    builderM83476a.mo83320g(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.b
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83522p(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    builderM83476a.mo83318e(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.b
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83522p(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    builderM83476a.mo83321h(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    builderM83476a.mo83317d(m83504G(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83476a.mo83314a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static CrashlyticsReport.Session.Event.Application.Execution.BinaryImage m83526t(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder builderM83478a = CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.m83478a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "name":
                    builderM83478a.mo83339c(jsonReader.nextString());
                    break;
                case "size":
                    builderM83478a.mo83340d(jsonReader.nextLong());
                    break;
                case "uuid":
                    builderM83478a.m83480f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    builderM83478a.mo83338b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83478a.mo83337a();
    }

    /* JADX INFO: renamed from: u */
    private static CrashlyticsReport.Session.Event.Device m83527u(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Device.Builder builderM83486a = CrashlyticsReport.Session.Event.Device.m83486a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "batteryLevel":
                    builderM83486a.mo83394b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    builderM83486a.mo83395c(jsonReader.nextInt());
                    break;
                case "orientation":
                    builderM83486a.mo83397e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    builderM83486a.mo83396d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    builderM83486a.mo83399g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    builderM83486a.mo83398f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83486a.mo83393a();
    }

    /* JADX INFO: renamed from: v */
    private static CrashlyticsReport.Session.Event.Application.Execution m83528v(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Builder builderM83477a = CrashlyticsReport.Session.Event.Application.Execution.m83477a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "appExitInfo":
                    builderM83477a.mo83328b(m83519m(jsonReader));
                    break;
                case "threads":
                    builderM83477a.mo83332f(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.g
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83500C(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    builderM83477a.mo83331e(m83499B(jsonReader));
                    break;
                case "binaries":
                    builderM83477a.mo83329c(m83520n(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.h
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        /* JADX INFO: renamed from: a */
                        public final Object mo83537a(JsonReader jsonReader2) {
                            return CrashlyticsReportJsonTransform.m83526t(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    builderM83477a.mo83330d(m83529w(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83477a.mo83327a();
    }

    /* JADX INFO: renamed from: w */
    private static CrashlyticsReport.Session.Event.Application.Execution.Exception m83529w(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder builderM83481a = CrashlyticsReport.Session.Event.Application.Execution.Exception.m83481a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    builderM83481a.mo83349c(m83520n(jsonReader, new C11859i()));
                    break;
                case "reason":
                    builderM83481a.mo83351e(jsonReader.nextString());
                    break;
                case "type":
                    builderM83481a.mo83352f(jsonReader.nextString());
                    break;
                case "causedBy":
                    builderM83481a.mo83348b(m83529w(jsonReader));
                    break;
                case "overflowCount":
                    builderM83481a.mo83350d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83481a.mo83347a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame m83530x(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder builderM83484a = CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.m83484a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "offset":
                    builderM83484a.mo83375d(jsonReader.nextLong());
                    break;
                case "symbol":
                    builderM83484a.mo83377f(jsonReader.nextString());
                    break;
                case "pc":
                    builderM83484a.mo83376e(jsonReader.nextLong());
                    break;
                case "file":
                    builderM83484a.mo83373b(jsonReader.nextString());
                    break;
                case "importance":
                    builderM83484a.mo83374c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83484a.mo83372a();
    }

    /* JADX INFO: renamed from: y */
    private static CrashlyticsReport.Session.Event.Log m83531y(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Log.Builder builderM83487a = CrashlyticsReport.Session.Event.Log.m83487a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                builderM83487a.mo83402b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return builderM83487a.mo83401a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static CrashlyticsReport.Session.Event.RolloutAssignment m83532z(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.RolloutAssignment.Builder builderM83488a = CrashlyticsReport.Session.Event.RolloutAssignment.m83488a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "parameterKey":
                    builderM83488a.mo83408b(jsonReader.nextString());
                    break;
                case "templateVersion":
                    builderM83488a.mo83411e(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    builderM83488a.mo83410d(m83506I(jsonReader));
                    break;
                case "parameterValue":
                    builderM83488a.mo83409c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builderM83488a.mo83407a();
    }

    /* JADX INFO: renamed from: L */
    public CrashlyticsReport m83533L(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport crashlyticsReportM83505H = m83505H(jsonReader);
                jsonReader.close();
                return crashlyticsReportM83505H;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e3) {
            throw new IOException(e3);
        }
    }

    /* JADX INFO: renamed from: M */
    public String m83534M(CrashlyticsReport crashlyticsReport) {
        return f89826a.mo84952a(crashlyticsReport);
    }

    /* JADX INFO: renamed from: j */
    public CrashlyticsReport.Session.Event m83535j(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport.Session.Event eventM83524r = m83524r(jsonReader);
                jsonReader.close();
                return eventM83524r;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e3) {
            throw new IOException(e3);
        }
    }

    /* JADX INFO: renamed from: k */
    public String m83536k(CrashlyticsReport.Session.Event event) {
        return f89826a.mo84952a(event);
    }
}
