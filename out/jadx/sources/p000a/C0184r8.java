package p000a;

import android.os.Build;
import com.google.gson.Gson;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import timber.log.Timber;
import zone.bi.mobile.fingerprint.api.FingerprintSdk;
import zone.bi.mobile.fingerprint.api.FingerprintSdkFactory;
import zone.bi.mobile.fingerprint.api.LazyInitializeParameterCallback;
import zone.bi.mobile.fingerprint.api.ParameterType;

/* JADX INFO: renamed from: a.r8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0184r8 implements InterfaceC0084h8 {

    /* JADX INFO: renamed from: a */
    public final FingerprintSdkFactory f996a;

    /* JADX INFO: renamed from: b */
    public final C0094i8 f997b;

    public C0184r8(FingerprintSdkFactory bizoneFingerprintFactory, C0094i8 systemProperties) {
        Intrinsics.m151744j(bizoneFingerprintFactory, "bizoneFingerprintFactory");
        Intrinsics.m151744j(systemProperties, "systemProperties");
        this.f996a = bizoneFingerprintFactory;
        this.f997b = systemProperties;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009d  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:37:0x010f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0157  */
    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    /* JADX WARN: Code duplicated, block: B:55:0x017a A[Catch: Exception -> 0x0191, TryCatch #2 {Exception -> 0x0191, blocks: (B:53:0x0176, B:55:0x017a, B:58:0x0193), top: B:96:0x0176 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a7 A[PHI: r4
      0x01a7: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v11 java.lang.String) binds: [B:59:0x01a4, B:64:0x01d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000a.InterfaceC0084h8
    /* JADX INFO: renamed from: a */
    public final C0124l8 mo68a() {
        String FINGERPRINT;
        String MODEL;
        C0094i8 c0094i8;
        String str;
        String line;
        String PRODUCT;
        String MODEL2;
        C0202t6 c0202t6 = (C0202t6) new Gson().m87082m((String) mo69a(new C0150o4(CollectionsKt.m151048t(ParameterType.Compromised, ParameterType.Emulator, ParameterType.RdpConnection, ParameterType.RdpConnectionDuration, ParameterType.Debugger))), C0202t6.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c0202t6.m134a() >= 16) {
            linkedHashMap.put(EnumC0212u6.COMPROMISED, String.valueOf(c0202t6.m134a()));
        }
        String MANUFACTURER = Build.MANUFACTURER;
        Process processExec = null;
        if (Intrinsics.m151739e(MANUFACTURER, "Google") && Intrinsics.m151739e(Build.BRAND, AndroidStaticDeviceInfoDataSource.STORE_GOOGLE)) {
            String FINGERPRINT2 = Build.FINGERPRINT;
            Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
            if (StringsKt.m157971R(FINGERPRINT2, "google/sdk_gphone_", false, 2, null)) {
                Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                if (StringsKt.m157980z(FINGERPRINT2, ":user/release-keys", false, 2, null)) {
                    String PRODUCT2 = Build.PRODUCT;
                    Intrinsics.m151743i(PRODUCT2, "PRODUCT");
                    if (StringsKt.m157971R(PRODUCT2, "sdk_gphone_", false, 2, null)) {
                        String MODEL3 = Build.MODEL;
                        Intrinsics.m151743i(MODEL3, "MODEL");
                        if (!StringsKt.m157971R(MODEL3, "sdk_gphone_", false, 2, null)) {
                            Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                            if (StringsKt.m157971R(FINGERPRINT2, "google/sdk_gphone64_", false, 2, null)) {
                                Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                                if (StringsKt.m157980z(FINGERPRINT2, ":userdebug/dev-keys", false, 2, null)) {
                                    PRODUCT = Build.PRODUCT;
                                    Intrinsics.m151743i(PRODUCT, "PRODUCT");
                                    if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                        MODEL2 = Build.MODEL;
                                        Intrinsics.m151743i(MODEL2, "MODEL");
                                        if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                            FINGERPRINT = Build.FINGERPRINT;
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                    MODEL = Build.MODEL;
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                            Intrinsics.m151743i(MODEL, "MODEL");
                                                            if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        FINGERPRINT = Build.FINGERPRINT;
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                MODEL = Build.MODEL;
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                                    if (StringsKt.m157980z(FINGERPRINT2, ":user/release-keys", false, 2, null)) {
                                        PRODUCT = Build.PRODUCT;
                                        Intrinsics.m151743i(PRODUCT, "PRODUCT");
                                        if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                            MODEL2 = Build.MODEL;
                                            Intrinsics.m151743i(MODEL2, "MODEL");
                                            if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                                FINGERPRINT = Build.FINGERPRINT;
                                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                                if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                                    if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                        MODEL = Build.MODEL;
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                            Intrinsics.m151743i(MODEL, "MODEL");
                                                            if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                                if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            FINGERPRINT = Build.FINGERPRINT;
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                    MODEL = Build.MODEL;
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                            Intrinsics.m151743i(MODEL, "MODEL");
                                                            if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        FINGERPRINT = Build.FINGERPRINT;
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                MODEL = Build.MODEL;
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                FINGERPRINT = Build.FINGERPRINT;
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                        MODEL = Build.MODEL;
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                        if (StringsKt.m157971R(FINGERPRINT2, "google/sdk_gphone64_", false, 2, null)) {
                            Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                            if (StringsKt.m157980z(FINGERPRINT2, ":userdebug/dev-keys", false, 2, null)) {
                                Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                                if (StringsKt.m157980z(FINGERPRINT2, ":user/release-keys", false, 2, null)) {
                                    PRODUCT = Build.PRODUCT;
                                    Intrinsics.m151743i(PRODUCT, "PRODUCT");
                                    if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                        MODEL2 = Build.MODEL;
                                        Intrinsics.m151743i(MODEL2, "MODEL");
                                        if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                            FINGERPRINT = Build.FINGERPRINT;
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                    MODEL = Build.MODEL;
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                            Intrinsics.m151743i(MODEL, "MODEL");
                                                            if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        FINGERPRINT = Build.FINGERPRINT;
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                MODEL = Build.MODEL;
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    FINGERPRINT = Build.FINGERPRINT;
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                            MODEL = Build.MODEL;
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                PRODUCT = Build.PRODUCT;
                                Intrinsics.m151743i(PRODUCT, "PRODUCT");
                                if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                    MODEL2 = Build.MODEL;
                                    Intrinsics.m151743i(MODEL2, "MODEL");
                                    if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                        FINGERPRINT = Build.FINGERPRINT;
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                MODEL = Build.MODEL;
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    FINGERPRINT = Build.FINGERPRINT;
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                            MODEL = Build.MODEL;
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            FINGERPRINT = Build.FINGERPRINT;
                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                    MODEL = Build.MODEL;
                                    Intrinsics.m151743i(MODEL, "MODEL");
                                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                    if (StringsKt.m157971R(FINGERPRINT2, "google/sdk_gphone64_", false, 2, null)) {
                        Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                        if (StringsKt.m157980z(FINGERPRINT2, ":userdebug/dev-keys", false, 2, null)) {
                            Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                            if (StringsKt.m157980z(FINGERPRINT2, ":user/release-keys", false, 2, null)) {
                                PRODUCT = Build.PRODUCT;
                                Intrinsics.m151743i(PRODUCT, "PRODUCT");
                                if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                    MODEL2 = Build.MODEL;
                                    Intrinsics.m151743i(MODEL2, "MODEL");
                                    if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                        FINGERPRINT = Build.FINGERPRINT;
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                            if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                                MODEL = Build.MODEL;
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                        Intrinsics.m151743i(MODEL, "MODEL");
                                                        if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    FINGERPRINT = Build.FINGERPRINT;
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                            MODEL = Build.MODEL;
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                FINGERPRINT = Build.FINGERPRINT;
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                        MODEL = Build.MODEL;
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            PRODUCT = Build.PRODUCT;
                            Intrinsics.m151743i(PRODUCT, "PRODUCT");
                            if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                MODEL2 = Build.MODEL;
                                Intrinsics.m151743i(MODEL2, "MODEL");
                                if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                    FINGERPRINT = Build.FINGERPRINT;
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                            MODEL = Build.MODEL;
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                FINGERPRINT = Build.FINGERPRINT;
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                        MODEL = Build.MODEL;
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        FINGERPRINT = Build.FINGERPRINT;
                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                        if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                            if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                MODEL = Build.MODEL;
                                Intrinsics.m151743i(MODEL, "MODEL");
                                if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                    Intrinsics.m151743i(MODEL, "MODEL");
                                    if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                if (StringsKt.m157971R(FINGERPRINT2, "google/sdk_gphone64_", false, 2, null)) {
                    Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                    if (StringsKt.m157980z(FINGERPRINT2, ":userdebug/dev-keys", false, 2, null)) {
                        Intrinsics.m151743i(FINGERPRINT2, "FINGERPRINT");
                        if (StringsKt.m157980z(FINGERPRINT2, ":user/release-keys", false, 2, null)) {
                            PRODUCT = Build.PRODUCT;
                            Intrinsics.m151743i(PRODUCT, "PRODUCT");
                            if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                                MODEL2 = Build.MODEL;
                                Intrinsics.m151743i(MODEL2, "MODEL");
                                if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                    FINGERPRINT = Build.FINGERPRINT;
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                        if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                            MODEL = Build.MODEL;
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                    Intrinsics.m151743i(MODEL, "MODEL");
                                                    if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                FINGERPRINT = Build.FINGERPRINT;
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                        MODEL = Build.MODEL;
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            FINGERPRINT = Build.FINGERPRINT;
                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                    MODEL = Build.MODEL;
                                    Intrinsics.m151743i(MODEL, "MODEL");
                                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        PRODUCT = Build.PRODUCT;
                        Intrinsics.m151743i(PRODUCT, "PRODUCT");
                        if (StringsKt.m157971R(PRODUCT, "sdk_gphone64_", false, 2, null)) {
                            MODEL2 = Build.MODEL;
                            Intrinsics.m151743i(MODEL2, "MODEL");
                            if (!StringsKt.m157971R(MODEL2, "sdk_gphone64_", false, 2, null)) {
                                FINGERPRINT = Build.FINGERPRINT;
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                    if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                        MODEL = Build.MODEL;
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                                Intrinsics.m151743i(MODEL, "MODEL");
                                                if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            FINGERPRINT = Build.FINGERPRINT;
                            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                                    MODEL = Build.MODEL;
                                    Intrinsics.m151743i(MODEL, "MODEL");
                                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                        Intrinsics.m151743i(MODEL, "MODEL");
                                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                            Intrinsics.m151743i(MODEL, "MODEL");
                                            if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    FINGERPRINT = Build.FINGERPRINT;
                    Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                    if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                        Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                        if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                            MODEL = Build.MODEL;
                            Intrinsics.m151743i(MODEL, "MODEL");
                            if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                                Intrinsics.m151743i(MODEL, "MODEL");
                                if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                                    Intrinsics.m151743i(MODEL, "MODEL");
                                    if (StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
        } else {
            FINGERPRINT = Build.FINGERPRINT;
            Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
            if (StringsKt.m157971R(FINGERPRINT, "generic", false, 2, null)) {
                linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
            } else {
                Intrinsics.m151743i(FINGERPRINT, "FINGERPRINT");
                if (StringsKt.m157971R(FINGERPRINT, "unknown", false, 2, null)) {
                    linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                } else {
                    MODEL = Build.MODEL;
                    Intrinsics.m151743i(MODEL, "MODEL");
                    if (StringsKt.m158007W(MODEL, "google_sdk", false, 2, null)) {
                        linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                    } else {
                        Intrinsics.m151743i(MODEL, "MODEL");
                        if (StringsKt.m158007W(MODEL, "Emulator", false, 2, null)) {
                            linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                        } else {
                            Intrinsics.m151743i(MODEL, "MODEL");
                            if (!StringsKt.m158007W(MODEL, "Android SDK built for x86", false, 2, null) || (Intrinsics.m151739e("QC_Reference_Phone", Build.BOARD) && !StringsKt.m157954A("Xiaomi", MANUFACTURER, true))) {
                                linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                            } else {
                                Intrinsics.m151743i(MANUFACTURER, "MANUFACTURER");
                                if (StringsKt.m158007W(MANUFACTURER, "Genymotion", false, 2, null)) {
                                    linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                } else {
                                    String HOST = Build.HOST;
                                    Intrinsics.m151743i(HOST, "HOST");
                                    if (StringsKt.m157971R(HOST, "Build", false, 2, null)) {
                                        linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                    } else {
                                        String BRAND = Build.BRAND;
                                        Intrinsics.m151743i(BRAND, "BRAND");
                                        if (StringsKt.m157971R(BRAND, "generic", false, 2, null)) {
                                            String DEVICE = Build.DEVICE;
                                            Intrinsics.m151743i(DEVICE, "DEVICE");
                                            if (StringsKt.m157971R(DEVICE, "generic", false, 2, null)) {
                                                linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                            } else if (Intrinsics.m151739e(Build.PRODUCT, "google_sdk")) {
                                                linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                            } else {
                                                c0094i8 = this.f997b;
                                                c0094i8.getClass();
                                                Intrinsics.m151744j("ro.kernel.qemu", "propName");
                                                str = "";
                                                Intrinsics.m151744j("", "defaultResult");
                                                if (c0094i8.f515a) {
                                                    processExec = Runtime.getRuntime().exec("getprop \"ro.kernel.qemu\" \"\"");
                                                    line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
                                                    Intrinsics.m151743i(line, "reader.readLine()");
                                                    processExec.destroy();
                                                    str = line;
                                                } else {
                                                    try {
                                                        if (c0094i8.f516b == null) {
                                                            c0094i8.f516b = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
                                                        }
                                                        Method method = c0094i8.f516b;
                                                        Intrinsics.m151741g(method);
                                                        line = (String) method.invoke(null, "ro.kernel.qemu", "");
                                                        if (line != null) {
                                                            str = line;
                                                        }
                                                    } catch (Exception e3) {
                                                        Timber.INSTANCE.mo168038a(e3.toString(), new Object[0]);
                                                        c0094i8.f516b = null;
                                                        c0094i8.f515a = true;
                                                        try {
                                                            try {
                                                                processExec = Runtime.getRuntime().exec("getprop \"ro.kernel.qemu\" \"\"");
                                                                line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
                                                                Intrinsics.m151743i(line, "reader.readLine()");
                                                                processExec.destroy();
                                                            } catch (IOException e4) {
                                                                Timber.INSTANCE.mo168038a(e4.toString(), new Object[0]);
                                                                if (processExec != null) {
                                                                    processExec.destroy();
                                                                }
                                                            }
                                                        } catch (Throwable th) {
                                                            if (processExec != null) {
                                                                processExec.destroy();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                if (Intrinsics.m151739e(str, "1")) {
                                                    linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                                }
                                            }
                                        } else if (Intrinsics.m151739e(Build.PRODUCT, "google_sdk")) {
                                            c0094i8 = this.f997b;
                                            c0094i8.getClass();
                                            Intrinsics.m151744j("ro.kernel.qemu", "propName");
                                            str = "";
                                            Intrinsics.m151744j("", "defaultResult");
                                            if (c0094i8.f515a) {
                                                if (c0094i8.f516b == null) {
                                                    c0094i8.f516b = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
                                                }
                                                Method method2 = c0094i8.f516b;
                                                Intrinsics.m151741g(method2);
                                                line = (String) method2.invoke(null, "ro.kernel.qemu", "");
                                                if (line != null) {
                                                    str = line;
                                                }
                                            } else {
                                                processExec = Runtime.getRuntime().exec("getprop \"ro.kernel.qemu\" \"\"");
                                                line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
                                                Intrinsics.m151743i(line, "reader.readLine()");
                                                processExec.destroy();
                                                str = line;
                                            }
                                            if (Intrinsics.m151739e(str, "1")) {
                                                linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                            }
                                        } else {
                                            linkedHashMap.put(EnumC0212u6.EMULATOR, String.valueOf(c0202t6.m136c()));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (c0202t6.m137d() != 0) {
            linkedHashMap.put(EnumC0212u6.RDP_CONNECTION, String.valueOf(c0202t6.m137d()));
        }
        if (c0202t6.m138e() != 0) {
            linkedHashMap.put(EnumC0212u6.RDP_CONNECTION_DURATION, String.valueOf(c0202t6.m138e()));
        }
        int i3 = C0092i6.f507a;
        if (i3 != 6 && i3 != 7 && c0202t6.m135b() > 1) {
            linkedHashMap.put(EnumC0212u6.DEBUGGER, String.valueOf(c0202t6.m135b()));
        }
        return new C0124l8(linkedHashMap.isEmpty(), linkedHashMap);
    }

    @Override // p000a.InterfaceC0084h8
    /* JADX INFO: renamed from: a */
    public final Object mo69a(C0150o4 fingerprintSettings) {
        Intrinsics.m151744j(fingerprintSettings, "fingerprintSettings");
        FingerprintSdk fingerprintSdkCreate = this.f996a.create(fingerprintSettings);
        Intrinsics.m151743i(fingerprintSdkCreate, "bizoneFingerprintFactory…eate(fingerprintSettings)");
        fingerprintSdkCreate.initializeLazyParams((LazyInitializeParameterCallback) null);
        Object report = fingerprintSdkCreate.getReport();
        fingerprintSdkCreate.releaseDependencies();
        return report;
    }

    @Override // p000a.InterfaceC0084h8
    /* JADX INFO: renamed from: b */
    public final String mo70b() {
        String str = (String) mo69a(new C0150o4(CollectionsKt.m151033e(ParameterType.LocalIPv4)));
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j("0.0.0.0", "default");
        try {
            return new JSONObject(str).get(ParameterType.LocalIPv4.toString()).toString();
        } catch (Exception e3) {
            Timber.INSTANCE.mo168039b(e3);
            return "0.0.0.0";
        }
    }
}
