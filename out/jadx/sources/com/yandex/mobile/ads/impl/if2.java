package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class if2 implements n82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153761a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final f52 f153762b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final t52 f153763c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final List<f32> f153764d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final l82 f153765e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final b91 f153766f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final hj1 f153767g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private AbstractC22817y7 f153768h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private lr0 f153769i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private C21767i3 f153770j;

    /* JADX INFO: renamed from: k */
    private boolean f153771k;

    public if2(@NotNull Context context, @NotNull f52 videoAdPosition, @Nullable t52 t52Var, @NotNull List<f32> verifications, @NotNull l82 eventsTracker, @NotNull b91 omSdkVastPropertiesCreator, @NotNull hj1 reporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdPosition, "videoAdPosition");
        Intrinsics.m151744j(verifications, "verifications");
        Intrinsics.m151744j(eventsTracker, "eventsTracker");
        Intrinsics.m151744j(omSdkVastPropertiesCreator, "omSdkVastPropertiesCreator");
        Intrinsics.m151744j(reporter, "reporter");
        this.f153761a = context;
        this.f153762b = videoAdPosition;
        this.f153763c = t52Var;
        this.f153764d = verifications;
        this.f153765e = eventsTracker;
        this.f153766f = omSdkVastPropertiesCreator;
        this.f153767g = reporter;
    }

    /* JADX INFO: renamed from: a */
    public static final void m137441a(if2 if2Var, g32 g32Var) {
        if2Var.getClass();
        if2Var.f153765e.m138498a(g32Var.m136583b(), "verificationNotExecuted", MapsKt.m151196g(TuplesKt.m150704a("[REASON]", String.valueOf(g32Var.m136582a().m136584a()))));
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137442a() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137443a(float f3) {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138637a(f3);
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137444a(float f3, long j3) {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138638a(j3 / 1000, f3);
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137445a(@NotNull View view, @NotNull List<g42> friendlyOverlays) {
        u80 u80Var;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        mo137458k();
        this.f153771k = false;
        Unit unit = Unit.f175455a;
        try {
            Context context = this.f153761a;
            hf2 hf2Var = new hf2(this);
            q81 q81Var = new q81(context, hf2Var);
            int i3 = r81.f157598e;
            y81 y81VarM143525a = new z81(context, hf2Var, q81Var, r81.C22361a.m140276a(), new a91()).m143525a(this.f153764d);
            if (y81VarM143525a != null) {
                AbstractC22817y7 abstractC22817y7M143106b = y81VarM143525a.m143106b();
                abstractC22817y7M143106b.mo140048a(view);
                this.f153768h = abstractC22817y7M143106b;
                this.f153769i = y81VarM143525a.m143107c();
                this.f153770j = y81VarM143525a.m143105a();
            }
        } catch (Exception e3) {
            dl0.m135498c(new Object[0]);
            this.f153767g.reportError("Failed to execute safely", e3);
        }
        AbstractC22817y7 abstractC22817y7 = this.f153768h;
        if (abstractC22817y7 != null) {
            for (g42 g42Var : friendlyOverlays) {
                View viewM136590c = g42Var.m136590c();
                if (viewM136590c != null) {
                    Unit unit2 = Unit.f175455a;
                    try {
                        g42.EnumC21649a purpose = g42Var.m136589b();
                        Intrinsics.m151744j(purpose, "purpose");
                        int iOrdinal = purpose.ordinal();
                        if (iOrdinal == 0) {
                            u80Var = u80.f159141b;
                        } else if (iOrdinal == 1) {
                            u80Var = u80.f159142c;
                        } else if (iOrdinal == 2) {
                            u80Var = u80.f159143d;
                        } else {
                            if (iOrdinal != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            u80Var = u80.f159144e;
                        }
                        abstractC22817y7.mo140049a(viewM136590c, u80Var, g42Var.m136588a());
                    } catch (Exception e4) {
                        dl0.m135498c(new Object[0]);
                        this.f153767g.reportError("Failed to execute safely", e4);
                    }
                }
            }
        }
        AbstractC22817y7 abstractC22817y8 = this.f153768h;
        if (abstractC22817y8 != null) {
            try {
                if (!this.f153771k) {
                    abstractC22817y8.mo140051b();
                }
            } catch (Exception e5) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e5);
            }
        }
        C21767i3 c21767i3 = this.f153770j;
        if (c21767i3 != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                b91 b91Var = this.f153766f;
                t52 t52Var = this.f153763c;
                f52 f52Var = this.f153762b;
                b91Var.getClass();
                c21767i3.m137208a(b91.m134259a(t52Var, f52Var));
            } catch (Exception e6) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e6);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137446a(@NotNull c52 error) {
        Intrinsics.m151744j(error, "error");
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137447a(@NotNull n82.EnumC22114a quartile) {
        Intrinsics.m151744j(quartile, "quartile");
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (!this.f153771k) {
                    int iOrdinal = quartile.ordinal();
                    if (iOrdinal == 0) {
                        lr0Var.m138642e();
                    } else if (iOrdinal == 1) {
                        lr0Var.m138643f();
                    } else if (iOrdinal == 2) {
                        lr0Var.m138647j();
                    }
                }
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: a */
    public final void mo137448a(@NotNull String assetName) {
        Intrinsics.m151744j(assetName, "assetName");
        mo137460m();
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: b */
    public final void mo137449b() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138641d();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: c */
    public final void mo137450c() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138645h();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: d */
    public final void mo137451d() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138644g();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: e */
    public final void mo137452e() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138646i();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: f */
    public final void mo137453f() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138640c();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: g */
    public final void mo137454g() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: h */
    public final void mo137455h() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: i */
    public final void mo137456i() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: j */
    public final void mo137457j() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138639b();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: k */
    public final void mo137458k() {
        AbstractC22817y7 abstractC22817y7 = this.f153768h;
        if (abstractC22817y7 != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                abstractC22817y7.mo140047a();
                this.f153768h = null;
                this.f153769i = null;
                this.f153770j = null;
                this.f153771k = true;
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: l */
    public final void mo137459l() {
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: m */
    public final void mo137460m() {
        lr0 lr0Var = this.f153769i;
        if (lr0Var != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                lr0Var.m138636a();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.n82
    /* JADX INFO: renamed from: n */
    public final void mo137461n() {
        C21767i3 c21767i3 = this.f153770j;
        if (c21767i3 != null) {
            try {
                if (this.f153771k) {
                    return;
                }
                c21767i3.m137207a();
            } catch (Exception e3) {
                dl0.m135498c(new Object[0]);
                this.f153767g.reportError("Failed to execute safely", e3);
            }
        }
    }
}
