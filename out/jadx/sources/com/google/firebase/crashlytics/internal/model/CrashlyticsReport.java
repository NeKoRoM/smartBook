package com.google.firebase.crashlytics.internal.model;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
@Encodable
public abstract class CrashlyticsReport {

    /* JADX INFO: renamed from: a */
    private static final Charset f89821a = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: loaded from: classes14.dex */
    @AutoValue
    public static abstract class ApplicationExitInfo {

        /* JADX INFO: loaded from: classes2.dex */
        @AutoValue
        public static abstract class BuildIdMappingForArch {

            /* JADX INFO: loaded from: classes5.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract BuildIdMappingForArch mo83213a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83214b(String str);

                /* JADX INFO: renamed from: c */
                public abstract Builder mo83215c(String str);

                /* JADX INFO: renamed from: d */
                public abstract Builder mo83216d(String str);
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83463a() {
                return new C11827xb26d2aa8.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract String mo83210b();

            /* JADX INFO: renamed from: c */
            public abstract String mo83211c();

            /* JADX INFO: renamed from: d */
            public abstract String mo83212d();
        }

        /* JADX INFO: loaded from: classes8.dex */
        @AutoValue.Builder
        public static abstract class Builder {
            /* JADX INFO: renamed from: a */
            public abstract ApplicationExitInfo mo83200a();

            /* JADX INFO: renamed from: b */
            public abstract Builder mo83201b(List list);

            /* JADX INFO: renamed from: c */
            public abstract Builder mo83202c(int i3);

            /* JADX INFO: renamed from: d */
            public abstract Builder mo83203d(int i3);

            /* JADX INFO: renamed from: e */
            public abstract Builder mo83204e(String str);

            /* JADX INFO: renamed from: f */
            public abstract Builder mo83205f(long j3);

            /* JADX INFO: renamed from: g */
            public abstract Builder mo83206g(int i3);

            /* JADX INFO: renamed from: h */
            public abstract Builder mo83207h(long j3);

            /* JADX INFO: renamed from: i */
            public abstract Builder mo83208i(long j3);

            /* JADX INFO: renamed from: j */
            public abstract Builder mo83209j(String str);
        }

        /* JADX INFO: renamed from: a */
        public static Builder m83462a() {
            return new AutoValue_CrashlyticsReport_ApplicationExitInfo.Builder();
        }

        /* JADX INFO: renamed from: b */
        public abstract List mo83191b();

        /* JADX INFO: renamed from: c */
        public abstract int mo83192c();

        /* JADX INFO: renamed from: d */
        public abstract int mo83193d();

        /* JADX INFO: renamed from: e */
        public abstract String mo83194e();

        /* JADX INFO: renamed from: f */
        public abstract long mo83195f();

        /* JADX INFO: renamed from: g */
        public abstract int mo83196g();

        /* JADX INFO: renamed from: h */
        public abstract long mo83197h();

        /* JADX INFO: renamed from: i */
        public abstract long mo83198i();

        /* JADX INFO: renamed from: j */
        public abstract String mo83199j();
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Architecture {
    }

    /* JADX INFO: loaded from: classes.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract CrashlyticsReport mo83178a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo83179b(ApplicationExitInfo applicationExitInfo);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo83180c(String str);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo83181d(String str);

        /* JADX INFO: renamed from: e */
        public abstract Builder mo83182e(String str);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo83183f(String str);

        /* JADX INFO: renamed from: g */
        public abstract Builder mo83184g(String str);

        /* JADX INFO: renamed from: h */
        public abstract Builder mo83185h(String str);

        /* JADX INFO: renamed from: i */
        public abstract Builder mo83186i(String str);

        /* JADX INFO: renamed from: j */
        public abstract Builder mo83187j(FilesPayload filesPayload);

        /* JADX INFO: renamed from: k */
        public abstract Builder mo83188k(int i3);

        /* JADX INFO: renamed from: l */
        public abstract Builder mo83189l(String str);

        /* JADX INFO: renamed from: m */
        public abstract Builder mo83190m(Session session);
    }

    /* JADX INFO: loaded from: classes5.dex */
    @AutoValue
    public static abstract class CustomAttribute {

        @AutoValue.Builder
        public static abstract class Builder {
            /* JADX INFO: renamed from: a */
            public abstract CustomAttribute mo83219a();

            /* JADX INFO: renamed from: b */
            public abstract Builder mo83220b(String str);

            /* JADX INFO: renamed from: c */
            public abstract Builder mo83221c(String str);
        }

        /* JADX INFO: renamed from: a */
        public static Builder m83464a() {
            return new AutoValue_CrashlyticsReport_CustomAttribute.Builder();
        }

        /* JADX INFO: renamed from: b */
        public abstract String mo83217b();

        /* JADX INFO: renamed from: c */
        public abstract String mo83218c();
    }

    /* JADX INFO: loaded from: classes5.dex */
    @AutoValue
    public static abstract class FilesPayload {

        /* JADX INFO: loaded from: classes8.dex */
        @AutoValue.Builder
        public static abstract class Builder {
            /* JADX INFO: renamed from: a */
            public abstract FilesPayload mo83224a();

            /* JADX INFO: renamed from: b */
            public abstract Builder mo83225b(List list);

            /* JADX INFO: renamed from: c */
            public abstract Builder mo83226c(String str);
        }

        /* JADX INFO: loaded from: classes11.dex */
        @AutoValue
        public static abstract class File {

            /* JADX INFO: loaded from: classes6.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract File mo83229a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83230b(byte[] bArr);

                /* JADX INFO: renamed from: c */
                public abstract Builder mo83231c(String str);
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83466a() {
                return new AutoValue_CrashlyticsReport_FilesPayload_File.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract byte[] mo83227b();

            /* JADX INFO: renamed from: c */
            public abstract String mo83228c();
        }

        /* JADX INFO: renamed from: a */
        public static Builder m83465a() {
            return new AutoValue_CrashlyticsReport_FilesPayload.Builder();
        }

        /* JADX INFO: renamed from: b */
        public abstract List mo83222b();

        /* JADX INFO: renamed from: c */
        public abstract String mo83223c();
    }

    /* JADX INFO: loaded from: classes.dex */
    @AutoValue
    public static abstract class Session {

        /* JADX INFO: loaded from: classes5.dex */
        @AutoValue
        public static abstract class Application {

            /* JADX INFO: loaded from: classes14.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract Application mo83265a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83266b(String str);

                /* JADX INFO: renamed from: c */
                public abstract Builder mo83267c(String str);

                /* JADX INFO: renamed from: d */
                public abstract Builder mo83268d(String str);

                /* JADX INFO: renamed from: e */
                public abstract Builder mo83269e(String str);

                /* JADX INFO: renamed from: f */
                public abstract Builder mo83270f(String str);

                /* JADX INFO: renamed from: g */
                public abstract Builder mo83271g(String str);
            }

            /* JADX INFO: loaded from: classes13.dex */
            @AutoValue
            public static abstract class Organization {

                @AutoValue.Builder
                public static abstract class Builder {
                }

                /* JADX INFO: renamed from: a */
                public abstract String mo83272a();
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83472a() {
                return new AutoValue_CrashlyticsReport_Session_Application.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract String mo83258b();

            /* JADX INFO: renamed from: c */
            public abstract String mo83259c();

            /* JADX INFO: renamed from: d */
            public abstract String mo83260d();

            /* JADX INFO: renamed from: e */
            public abstract String mo83261e();

            /* JADX INFO: renamed from: f */
            public abstract String mo83262f();

            /* JADX INFO: renamed from: g */
            public abstract Organization mo83263g();

            /* JADX INFO: renamed from: h */
            public abstract String mo83264h();
        }

        /* JADX INFO: loaded from: classes6.dex */
        @AutoValue.Builder
        public static abstract class Builder {
            /* JADX INFO: renamed from: a */
            public abstract Session mo83245a();

            /* JADX INFO: renamed from: b */
            public abstract Builder mo83246b(Application application);

            /* JADX INFO: renamed from: c */
            public abstract Builder mo83247c(String str);

            /* JADX INFO: renamed from: d */
            public abstract Builder mo83248d(boolean z2);

            /* JADX INFO: renamed from: e */
            public abstract Builder mo83249e(Device device);

            /* JADX INFO: renamed from: f */
            public abstract Builder mo83250f(Long l2);

            /* JADX INFO: renamed from: g */
            public abstract Builder mo83251g(List list);

            /* JADX INFO: renamed from: h */
            public abstract Builder mo83252h(String str);

            /* JADX INFO: renamed from: i */
            public abstract Builder mo83253i(int i3);

            /* JADX INFO: renamed from: j */
            public abstract Builder mo83254j(String str);

            /* JADX INFO: renamed from: k */
            public Builder m83473k(byte[] bArr) {
                return mo83254j(new String(bArr, CrashlyticsReport.f89821a));
            }

            /* JADX INFO: renamed from: l */
            public abstract Builder mo83255l(OperatingSystem operatingSystem);

            /* JADX INFO: renamed from: m */
            public abstract Builder mo83256m(long j3);

            /* JADX INFO: renamed from: n */
            public abstract Builder mo83257n(User user);
        }

        /* JADX INFO: loaded from: classes12.dex */
        @AutoValue
        public static abstract class Device {

            /* JADX INFO: loaded from: classes13.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract Device mo83282a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83283b(int i3);

                /* JADX INFO: renamed from: c */
                public abstract Builder mo83284c(int i3);

                /* JADX INFO: renamed from: d */
                public abstract Builder mo83285d(long j3);

                /* JADX INFO: renamed from: e */
                public abstract Builder mo83286e(String str);

                /* JADX INFO: renamed from: f */
                public abstract Builder mo83287f(String str);

                /* JADX INFO: renamed from: g */
                public abstract Builder mo83288g(String str);

                /* JADX INFO: renamed from: h */
                public abstract Builder mo83289h(long j3);

                /* JADX INFO: renamed from: i */
                public abstract Builder mo83290i(boolean z2);

                /* JADX INFO: renamed from: j */
                public abstract Builder mo83291j(int i3);
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83474a() {
                return new AutoValue_CrashlyticsReport_Session_Device.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract int mo83273b();

            /* JADX INFO: renamed from: c */
            public abstract int mo83274c();

            /* JADX INFO: renamed from: d */
            public abstract long mo83275d();

            /* JADX INFO: renamed from: e */
            public abstract String mo83276e();

            /* JADX INFO: renamed from: f */
            public abstract String mo83277f();

            /* JADX INFO: renamed from: g */
            public abstract String mo83278g();

            /* JADX INFO: renamed from: h */
            public abstract long mo83279h();

            /* JADX INFO: renamed from: i */
            public abstract int mo83280i();

            /* JADX INFO: renamed from: j */
            public abstract boolean mo83281j();
        }

        /* JADX INFO: loaded from: classes4.dex */
        @AutoValue
        public static abstract class Event {

            /* JADX INFO: loaded from: classes8.dex */
            @AutoValue
            public static abstract class Application {

                /* JADX INFO: loaded from: classes2.dex */
                @AutoValue.Builder
                public static abstract class Builder {
                    /* JADX INFO: renamed from: a */
                    public abstract Application mo83314a();

                    /* JADX INFO: renamed from: b */
                    public abstract Builder mo83315b(List list);

                    /* JADX INFO: renamed from: c */
                    public abstract Builder mo83316c(Boolean bool);

                    /* JADX INFO: renamed from: d */
                    public abstract Builder mo83317d(ProcessDetails processDetails);

                    /* JADX INFO: renamed from: e */
                    public abstract Builder mo83318e(List list);

                    /* JADX INFO: renamed from: f */
                    public abstract Builder mo83319f(Execution execution);

                    /* JADX INFO: renamed from: g */
                    public abstract Builder mo83320g(List list);

                    /* JADX INFO: renamed from: h */
                    public abstract Builder mo83321h(int i3);
                }

                /* JADX INFO: loaded from: classes4.dex */
                @AutoValue
                public static abstract class Execution {

                    /* JADX INFO: loaded from: classes.dex */
                    @AutoValue
                    public static abstract class BinaryImage {

                        /* JADX INFO: loaded from: classes6.dex */
                        @AutoValue.Builder
                        public static abstract class Builder {
                            /* JADX INFO: renamed from: a */
                            public abstract BinaryImage mo83337a();

                            /* JADX INFO: renamed from: b */
                            public abstract Builder mo83338b(long j3);

                            /* JADX INFO: renamed from: c */
                            public abstract Builder mo83339c(String str);

                            /* JADX INFO: renamed from: d */
                            public abstract Builder mo83340d(long j3);

                            /* JADX INFO: renamed from: e */
                            public abstract Builder mo83341e(String str);

                            /* JADX INFO: renamed from: f */
                            public Builder m83480f(byte[] bArr) {
                                return mo83341e(new String(bArr, CrashlyticsReport.f89821a));
                            }
                        }

                        /* JADX INFO: renamed from: a */
                        public static Builder m83478a() {
                            return new C11838xfe724d07.Builder();
                        }

                        /* JADX INFO: renamed from: b */
                        public abstract long mo83333b();

                        /* JADX INFO: renamed from: c */
                        public abstract String mo83334c();

                        /* JADX INFO: renamed from: d */
                        public abstract long mo83335d();

                        /* JADX INFO: renamed from: e */
                        public abstract String mo83336e();

                        /* JADX INFO: renamed from: f */
                        public byte[] m83479f() {
                            String strMo83336e = mo83336e();
                            if (strMo83336e != null) {
                                return strMo83336e.getBytes(CrashlyticsReport.f89821a);
                            }
                            return null;
                        }
                    }

                    /* JADX INFO: loaded from: classes11.dex */
                    @AutoValue.Builder
                    public static abstract class Builder {
                        /* JADX INFO: renamed from: a */
                        public abstract Execution mo83327a();

                        /* JADX INFO: renamed from: b */
                        public abstract Builder mo83328b(ApplicationExitInfo applicationExitInfo);

                        /* JADX INFO: renamed from: c */
                        public abstract Builder mo83329c(List list);

                        /* JADX INFO: renamed from: d */
                        public abstract Builder mo83330d(Exception exception);

                        /* JADX INFO: renamed from: e */
                        public abstract Builder mo83331e(Signal signal);

                        /* JADX INFO: renamed from: f */
                        public abstract Builder mo83332f(List list);
                    }

                    /* JADX INFO: loaded from: classes12.dex */
                    @AutoValue
                    public static abstract class Exception {

                        /* JADX INFO: loaded from: classes10.dex */
                        @AutoValue.Builder
                        public static abstract class Builder {
                            /* JADX INFO: renamed from: a */
                            public abstract Exception mo83347a();

                            /* JADX INFO: renamed from: b */
                            public abstract Builder mo83348b(Exception exception);

                            /* JADX INFO: renamed from: c */
                            public abstract Builder mo83349c(List list);

                            /* JADX INFO: renamed from: d */
                            public abstract Builder mo83350d(int i3);

                            /* JADX INFO: renamed from: e */
                            public abstract Builder mo83351e(String str);

                            /* JADX INFO: renamed from: f */
                            public abstract Builder mo83352f(String str);
                        }

                        /* JADX INFO: renamed from: a */
                        public static Builder m83481a() {
                            return new C11839xc2f5febc.Builder();
                        }

                        /* JADX INFO: renamed from: b */
                        public abstract Exception mo83342b();

                        /* JADX INFO: renamed from: c */
                        public abstract List mo83343c();

                        /* JADX INFO: renamed from: d */
                        public abstract int mo83344d();

                        /* JADX INFO: renamed from: e */
                        public abstract String mo83345e();

                        /* JADX INFO: renamed from: f */
                        public abstract String mo83346f();
                    }

                    /* JADX INFO: loaded from: classes7.dex */
                    @AutoValue
                    public static abstract class Signal {

                        /* JADX INFO: loaded from: classes13.dex */
                        @AutoValue.Builder
                        public static abstract class Builder {
                            /* JADX INFO: renamed from: a */
                            public abstract Signal mo83356a();

                            /* JADX INFO: renamed from: b */
                            public abstract Builder mo83357b(long j3);

                            /* JADX INFO: renamed from: c */
                            public abstract Builder mo83358c(String str);

                            /* JADX INFO: renamed from: d */
                            public abstract Builder mo83359d(String str);
                        }

                        /* JADX INFO: renamed from: a */
                        public static Builder m83482a() {
                            return new C11840x7c929f5b.Builder();
                        }

                        /* JADX INFO: renamed from: b */
                        public abstract long mo83353b();

                        /* JADX INFO: renamed from: c */
                        public abstract String mo83354c();

                        /* JADX INFO: renamed from: d */
                        public abstract String mo83355d();
                    }

                    /* JADX INFO: loaded from: classes7.dex */
                    @AutoValue
                    public static abstract class Thread {

                        /* JADX INFO: loaded from: classes2.dex */
                        @AutoValue.Builder
                        public static abstract class Builder {
                            /* JADX INFO: renamed from: a */
                            public abstract Thread mo83363a();

                            /* JADX INFO: renamed from: b */
                            public abstract Builder mo83364b(List list);

                            /* JADX INFO: renamed from: c */
                            public abstract Builder mo83365c(int i3);

                            /* JADX INFO: renamed from: d */
                            public abstract Builder mo83366d(String str);
                        }

                        /* JADX INFO: loaded from: classes8.dex */
                        @AutoValue
                        public static abstract class Frame {

                            /* JADX INFO: loaded from: classes3.dex */
                            @AutoValue.Builder
                            public static abstract class Builder {
                                /* JADX INFO: renamed from: a */
                                public abstract Frame mo83372a();

                                /* JADX INFO: renamed from: b */
                                public abstract Builder mo83373b(String str);

                                /* JADX INFO: renamed from: c */
                                public abstract Builder mo83374c(int i3);

                                /* JADX INFO: renamed from: d */
                                public abstract Builder mo83375d(long j3);

                                /* JADX INFO: renamed from: e */
                                public abstract Builder mo83376e(long j3);

                                /* JADX INFO: renamed from: f */
                                public abstract Builder mo83377f(String str);
                            }

                            /* JADX INFO: renamed from: a */
                            public static Builder m83484a() {
                                return new C11842xce3d994b.Builder();
                            }

                            /* JADX INFO: renamed from: b */
                            public abstract String mo83367b();

                            /* JADX INFO: renamed from: c */
                            public abstract int mo83368c();

                            /* JADX INFO: renamed from: d */
                            public abstract long mo83369d();

                            /* JADX INFO: renamed from: e */
                            public abstract long mo83370e();

                            /* JADX INFO: renamed from: f */
                            public abstract String mo83371f();
                        }

                        /* JADX INFO: renamed from: a */
                        public static Builder m83483a() {
                            return new C11841x7e3e3ebd.Builder();
                        }

                        /* JADX INFO: renamed from: b */
                        public abstract List mo83360b();

                        /* JADX INFO: renamed from: c */
                        public abstract int mo83361c();

                        /* JADX INFO: renamed from: d */
                        public abstract String mo83362d();
                    }

                    /* JADX INFO: renamed from: a */
                    public static Builder m83477a() {
                        return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution.Builder();
                    }

                    /* JADX INFO: renamed from: b */
                    public abstract ApplicationExitInfo mo83322b();

                    /* JADX INFO: renamed from: c */
                    public abstract List mo83323c();

                    /* JADX INFO: renamed from: d */
                    public abstract Exception mo83324d();

                    /* JADX INFO: renamed from: e */
                    public abstract Signal mo83325e();

                    /* JADX INFO: renamed from: f */
                    public abstract List mo83326f();
                }

                /* JADX INFO: loaded from: classes4.dex */
                @AutoValue
                public static abstract class ProcessDetails {

                    /* JADX INFO: loaded from: classes7.dex */
                    @AutoValue.Builder
                    public static abstract class Builder {
                        /* JADX INFO: renamed from: a */
                        public abstract ProcessDetails mo83382a();

                        /* JADX INFO: renamed from: b */
                        public abstract Builder mo83383b(boolean z2);

                        /* JADX INFO: renamed from: c */
                        public abstract Builder mo83384c(int i3);

                        /* JADX INFO: renamed from: d */
                        public abstract Builder mo83385d(int i3);

                        /* JADX INFO: renamed from: e */
                        public abstract Builder mo83386e(String str);
                    }

                    /* JADX INFO: renamed from: a */
                    public static Builder m83485a() {
                        return new C11843x94fa915f.Builder();
                    }

                    /* JADX INFO: renamed from: b */
                    public abstract int mo83378b();

                    /* JADX INFO: renamed from: c */
                    public abstract int mo83379c();

                    /* JADX INFO: renamed from: d */
                    public abstract String mo83380d();

                    /* JADX INFO: renamed from: e */
                    public abstract boolean mo83381e();
                }

                /* JADX INFO: renamed from: a */
                public static Builder m83476a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Application.Builder();
                }

                /* JADX INFO: renamed from: b */
                public abstract List mo83306b();

                /* JADX INFO: renamed from: c */
                public abstract Boolean mo83307c();

                /* JADX INFO: renamed from: d */
                public abstract ProcessDetails mo83308d();

                /* JADX INFO: renamed from: e */
                public abstract List mo83309e();

                /* JADX INFO: renamed from: f */
                public abstract Execution mo83310f();

                /* JADX INFO: renamed from: g */
                public abstract List mo83311g();

                /* JADX INFO: renamed from: h */
                public abstract int mo83312h();

                /* JADX INFO: renamed from: i */
                public abstract Builder mo83313i();
            }

            /* JADX INFO: loaded from: classes8.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract Event mo83299a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83300b(Application application);

                /* JADX INFO: renamed from: c */
                public abstract Builder mo83301c(Device device);

                /* JADX INFO: renamed from: d */
                public abstract Builder mo83302d(Log log);

                /* JADX INFO: renamed from: e */
                public abstract Builder mo83303e(RolloutsState rolloutsState);

                /* JADX INFO: renamed from: f */
                public abstract Builder mo83304f(long j3);

                /* JADX INFO: renamed from: g */
                public abstract Builder mo83305g(String str);
            }

            /* JADX INFO: loaded from: classes14.dex */
            @AutoValue
            public static abstract class Device {

                /* JADX INFO: loaded from: classes11.dex */
                @AutoValue.Builder
                public static abstract class Builder {
                    /* JADX INFO: renamed from: a */
                    public abstract Device mo83393a();

                    /* JADX INFO: renamed from: b */
                    public abstract Builder mo83394b(Double d3);

                    /* JADX INFO: renamed from: c */
                    public abstract Builder mo83395c(int i3);

                    /* JADX INFO: renamed from: d */
                    public abstract Builder mo83396d(long j3);

                    /* JADX INFO: renamed from: e */
                    public abstract Builder mo83397e(int i3);

                    /* JADX INFO: renamed from: f */
                    public abstract Builder mo83398f(boolean z2);

                    /* JADX INFO: renamed from: g */
                    public abstract Builder mo83399g(long j3);
                }

                /* JADX INFO: renamed from: a */
                public static Builder m83486a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Device.Builder();
                }

                /* JADX INFO: renamed from: b */
                public abstract Double mo83387b();

                /* JADX INFO: renamed from: c */
                public abstract int mo83388c();

                /* JADX INFO: renamed from: d */
                public abstract long mo83389d();

                /* JADX INFO: renamed from: e */
                public abstract int mo83390e();

                /* JADX INFO: renamed from: f */
                public abstract long mo83391f();

                /* JADX INFO: renamed from: g */
                public abstract boolean mo83392g();
            }

            /* JADX INFO: loaded from: classes3.dex */
            @AutoValue
            public static abstract class Log {

                @AutoValue.Builder
                public static abstract class Builder {
                    /* JADX INFO: renamed from: a */
                    public abstract Log mo83401a();

                    /* JADX INFO: renamed from: b */
                    public abstract Builder mo83402b(String str);
                }

                /* JADX INFO: renamed from: a */
                public static Builder m83487a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Log.Builder();
                }

                /* JADX INFO: renamed from: b */
                public abstract String mo83400b();
            }

            /* JADX INFO: loaded from: classes5.dex */
            @AutoValue
            public static abstract class RolloutAssignment {

                /* JADX INFO: loaded from: classes.dex */
                @AutoValue.Builder
                public static abstract class Builder {
                    /* JADX INFO: renamed from: a */
                    public abstract RolloutAssignment mo83407a();

                    /* JADX INFO: renamed from: b */
                    public abstract Builder mo83408b(String str);

                    /* JADX INFO: renamed from: c */
                    public abstract Builder mo83409c(String str);

                    /* JADX INFO: renamed from: d */
                    public abstract Builder mo83410d(RolloutVariant rolloutVariant);

                    /* JADX INFO: renamed from: e */
                    public abstract Builder mo83411e(long j3);
                }

                /* JADX INFO: loaded from: classes10.dex */
                @AutoValue
                public static abstract class RolloutVariant {

                    /* JADX INFO: loaded from: classes.dex */
                    @AutoValue.Builder
                    public static abstract class Builder {
                        /* JADX INFO: renamed from: a */
                        public abstract RolloutVariant mo83414a();

                        /* JADX INFO: renamed from: b */
                        public abstract Builder mo83415b(String str);

                        /* JADX INFO: renamed from: c */
                        public abstract Builder mo83416c(String str);
                    }

                    /* JADX INFO: renamed from: a */
                    public static Builder m83489a() {
                        return new C11847x87204092.Builder();
                    }

                    /* JADX INFO: renamed from: b */
                    public abstract String mo83412b();

                    /* JADX INFO: renamed from: c */
                    public abstract String mo83413c();
                }

                /* JADX INFO: renamed from: a */
                public static Builder m83488a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.Builder();
                }

                /* JADX INFO: renamed from: b */
                public abstract String mo83403b();

                /* JADX INFO: renamed from: c */
                public abstract String mo83404c();

                /* JADX INFO: renamed from: d */
                public abstract RolloutVariant mo83405d();

                /* JADX INFO: renamed from: e */
                public abstract long mo83406e();
            }

            /* JADX INFO: loaded from: classes12.dex */
            @AutoValue
            public static abstract class RolloutsState {

                /* JADX INFO: loaded from: classes11.dex */
                @AutoValue.Builder
                public static abstract class Builder {
                    /* JADX INFO: renamed from: a */
                    public abstract RolloutsState mo83418a();

                    /* JADX INFO: renamed from: b */
                    public abstract Builder mo83419b(List list);
                }

                /* JADX INFO: renamed from: a */
                public static Builder m83490a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_RolloutsState.Builder();
                }

                /* JADX INFO: renamed from: b */
                public abstract List mo83417b();
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83475a() {
                return new AutoValue_CrashlyticsReport_Session_Event.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract Application mo83292b();

            /* JADX INFO: renamed from: c */
            public abstract Device mo83293c();

            /* JADX INFO: renamed from: d */
            public abstract Log mo83294d();

            /* JADX INFO: renamed from: e */
            public abstract RolloutsState mo83295e();

            /* JADX INFO: renamed from: f */
            public abstract long mo83296f();

            /* JADX INFO: renamed from: g */
            public abstract String mo83297g();

            /* JADX INFO: renamed from: h */
            public abstract Builder mo83298h();
        }

        /* JADX INFO: loaded from: classes3.dex */
        @AutoValue
        public static abstract class OperatingSystem {

            /* JADX INFO: loaded from: classes10.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract OperatingSystem mo83424a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83425b(String str);

                /* JADX INFO: renamed from: c */
                public abstract Builder mo83426c(boolean z2);

                /* JADX INFO: renamed from: d */
                public abstract Builder mo83427d(int i3);

                /* JADX INFO: renamed from: e */
                public abstract Builder mo83428e(String str);
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83491a() {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract String mo83420b();

            /* JADX INFO: renamed from: c */
            public abstract int mo83421c();

            /* JADX INFO: renamed from: d */
            public abstract String mo83422d();

            /* JADX INFO: renamed from: e */
            public abstract boolean mo83423e();
        }

        /* JADX INFO: loaded from: classes13.dex */
        @AutoValue
        public static abstract class User {

            /* JADX INFO: loaded from: classes.dex */
            @AutoValue.Builder
            public static abstract class Builder {
                /* JADX INFO: renamed from: a */
                public abstract User mo83430a();

                /* JADX INFO: renamed from: b */
                public abstract Builder mo83431b(String str);
            }

            /* JADX INFO: renamed from: a */
            public static Builder m83492a() {
                return new AutoValue_CrashlyticsReport_Session_User.Builder();
            }

            /* JADX INFO: renamed from: b */
            public abstract String mo83429b();
        }

        /* JADX INFO: renamed from: a */
        public static Builder m83467a() {
            return new AutoValue_CrashlyticsReport_Session.Builder().mo83248d(false);
        }

        /* JADX INFO: renamed from: b */
        public abstract Application mo83232b();

        /* JADX INFO: renamed from: c */
        public abstract String mo83233c();

        /* JADX INFO: renamed from: d */
        public abstract Device mo83234d();

        /* JADX INFO: renamed from: e */
        public abstract Long mo83235e();

        /* JADX INFO: renamed from: f */
        public abstract List mo83236f();

        /* JADX INFO: renamed from: g */
        public abstract String mo83237g();

        /* JADX INFO: renamed from: h */
        public abstract int mo83238h();

        /* JADX INFO: renamed from: i */
        public abstract String mo83239i();

        /* JADX INFO: renamed from: j */
        public byte[] m83468j() {
            return mo83239i().getBytes(CrashlyticsReport.f89821a);
        }

        /* JADX INFO: renamed from: k */
        public abstract OperatingSystem mo83240k();

        /* JADX INFO: renamed from: l */
        public abstract long mo83241l();

        /* JADX INFO: renamed from: m */
        public abstract User mo83242m();

        /* JADX INFO: renamed from: n */
        public abstract boolean mo83243n();

        /* JADX INFO: renamed from: o */
        public abstract Builder mo83244o();

        /* JADX INFO: renamed from: p */
        Session m83469p(String str) {
            return mo83244o().mo83247c(str).mo83245a();
        }

        /* JADX INFO: renamed from: q */
        Session m83470q(List list) {
            return mo83244o().mo83251g(list).mo83245a();
        }

        /* JADX INFO: renamed from: r */
        Session m83471r(long j3, boolean z2, String str) {
            Builder builderMo83244o = mo83244o();
            builderMo83244o.mo83250f(Long.valueOf(j3));
            builderMo83244o.mo83248d(z2);
            if (str != null) {
                builderMo83244o.mo83257n(User.m83492a().mo83431b(str).mo83430a());
            }
            return builderMo83244o.mo83245a();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum Type {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    /* JADX INFO: renamed from: b */
    public static Builder m83454b() {
        return new AutoValue_CrashlyticsReport.Builder();
    }

    /* JADX INFO: renamed from: c */
    public abstract ApplicationExitInfo mo83165c();

    /* JADX INFO: renamed from: d */
    public abstract String mo83166d();

    /* JADX INFO: renamed from: e */
    public abstract String mo83167e();

    /* JADX INFO: renamed from: f */
    public abstract String mo83168f();

    /* JADX INFO: renamed from: g */
    public abstract String mo83169g();

    /* JADX INFO: renamed from: h */
    public abstract String mo83170h();

    /* JADX INFO: renamed from: i */
    public abstract String mo83171i();

    /* JADX INFO: renamed from: j */
    public abstract String mo83172j();

    /* JADX INFO: renamed from: k */
    public abstract FilesPayload mo83173k();

    /* JADX INFO: renamed from: l */
    public abstract int mo83174l();

    /* JADX INFO: renamed from: m */
    public abstract String mo83175m();

    /* JADX INFO: renamed from: n */
    public abstract Session mo83176n();

    /* JADX INFO: renamed from: o */
    protected abstract Builder mo83177o();

    /* JADX INFO: renamed from: p */
    public CrashlyticsReport m83455p(String str) {
        Builder builderMo83180c = mo83177o().mo83180c(str);
        if (mo83176n() != null) {
            builderMo83180c.mo83190m(mo83176n().m83469p(str));
        }
        return builderMo83180c.mo83178a();
    }

    /* JADX INFO: renamed from: q */
    public CrashlyticsReport m83456q(ApplicationExitInfo applicationExitInfo) {
        return applicationExitInfo == null ? this : mo83177o().mo83179b(applicationExitInfo).mo83178a();
    }

    /* JADX INFO: renamed from: r */
    public CrashlyticsReport m83457r(List list) {
        if (mo83176n() != null) {
            return mo83177o().mo83190m(mo83176n().m83470q(list)).mo83178a();
        }
        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
    }

    /* JADX INFO: renamed from: s */
    public CrashlyticsReport m83458s(String str) {
        return mo83177o().mo83183f(str).mo83178a();
    }

    /* JADX INFO: renamed from: t */
    public CrashlyticsReport m83459t(String str) {
        return mo83177o().mo83184g(str).mo83178a();
    }

    /* JADX INFO: renamed from: u */
    public CrashlyticsReport m83460u(FilesPayload filesPayload) {
        return mo83177o().mo83190m(null).mo83187j(filesPayload).mo83178a();
    }

    /* JADX INFO: renamed from: v */
    public CrashlyticsReport m83461v(long j3, boolean z2, String str) {
        Builder builderMo83177o = mo83177o();
        if (mo83176n() != null) {
            builderMo83177o.mo83190m(mo83176n().m83471r(j3, z2, str));
        }
        return builderMo83177o.mo83178a();
    }
}
