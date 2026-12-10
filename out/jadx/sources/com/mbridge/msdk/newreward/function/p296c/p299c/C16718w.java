package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.p229c.p231b.C16174a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.w */
/* JADX INFO: loaded from: classes8.dex */
public final class C16718w extends AbstractC16712q {

    /* JADX INFO: renamed from: a */
    private final C16686b f124602a;

    /* JADX INFO: renamed from: b */
    private final C16685a f124603b;

    /* JADX INFO: renamed from: c */
    private final C16707l f124604c;

    public C16718w(C16686b c16686b, C16685a c16685a, C16707l c16707l) {
        this.f124602a = c16686b;
        this.f124603b = c16685a;
        this.f124604c = c16707l;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16711p
    /* JADX INFO: renamed from: a */
    public final void mo113977a(int i3, InterfaceC16719x interfaceC16719x) throws Throwable {
        CampaignEx campaignExM113847h = this.f124603b.m113847h();
        if (TextUtils.isEmpty(campaignExM113847h.getMraid())) {
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113601a(this.f124602a, this.f124603b, this);
                interfaceC16719x.mo113603b(this.f124602a, this.f124603b, this);
                return;
            }
            return;
        }
        String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML);
        String md5 = SameMD5.getMD5(campaignExM113847h.getMraid());
        if (TextUtils.isEmpty(md5)) {
            md5 = String.valueOf(System.currentTimeMillis());
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    File file = new File(strM112503a, md5.concat(".html"));
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(("<script>" + C16174a.m111405a().m111410b() + "</script>" + campaignExM113847h.getMraid()).getBytes());
                        fileOutputStream2.flush();
                        campaignExM113847h.setMraid(file.getAbsolutePath());
                        fileOutputStream2.close();
                    } catch (Exception unused) {
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        campaignExM113847h.setMraid("");
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (interfaceC16719x != null) {
                            interfaceC16719x.mo113603b(this.f124602a, this.f124603b, this);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
        }
        if (interfaceC16719x != null) {
            interfaceC16719x.mo113603b(this.f124602a, this.f124603b, this);
        }
    }
}
