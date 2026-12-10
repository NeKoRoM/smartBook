package com.bytedance.sdk.component.DSW.p111Sg;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.DSW.AlY.YFl;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.YFl.AbstractC5919Sg;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.bytedance.sdk.component.p114Sg.YFl.NjR;
import com.bytedance.sdk.component.p114Sg.YFl.pDU;
import com.bytedance.sdk.component.p114Sg.YFl.rkt;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C13832nb;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class AlY extends AbstractC5917tN {
    pDU YFl;

    public AlY(AbstractC5951eT abstractC5951eT) {
        super(abstractC5951eT);
        this.YFl = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NjR YFl(rkt rktVar) {
        try {
            return rktVar.mo56857wN();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset YFl(NjR njR) {
        try {
            return njR != null ? njR.YFl(com.bytedance.sdk.component.p114Sg.YFl.p115Sg.NjR.YFl) : com.bytedance.sdk.component.p114Sg.YFl.p115Sg.NjR.YFl;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.p114Sg.YFl.p115Sg.NjR.YFl;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(C5913Sg c5913Sg, AbstractC5940EH abstractC5940EH) {
        if (c5913Sg == null || abstractC5940EH == null) {
            return;
        }
        c5913Sg.YFl(abstractC5940EH.NjR());
    }

    /* JADX INFO: renamed from: wN */
    private byte[] m56723wN(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes(C13832nb.f102272N));
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e3) {
                                YoT.YFl("PostExecutor", e3.toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (IOException e4) {
                            e = e4;
                            gZIPOutputStream = gZIPOutputStream2;
                            YoT.YFl("PostExecutor", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e5) {
                                    YoT.YFl("PostExecutor", e5.toString());
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th) {
                            th = th;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e6) {
                                    YoT.YFl("PostExecutor", e6.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                YoT.YFl("PostExecutor", e7.toString());
                                throw th;
                            }
                        }
                    } catch (IOException e8) {
                        e = e8;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e9) {
                YoT.YFl("PostExecutor", e9.toString());
            }
        } catch (IOException e10) {
            e = e10;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return byteArray;
    }

    public pDU AlY() {
        return this.YFl;
    }

    public void AlY(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.YFl = pDU.YFl(NjR.YFl("application/json; charset=utf-8"), str);
    }

    public C5913Sg YFl() {
        C5913Sg c5913Sg;
        try {
            AbstractC5941GA.YFl yFl = new AbstractC5941GA.YFl();
            if (TextUtils.isEmpty(this.qsH)) {
                return new C5913Sg(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            yFl.m56829Sg(this.qsH);
            if (this.YFl == null) {
                return new C5913Sg(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            YFl(yFl);
            yFl.YFl((Object) m56728Sg());
            AbstractC5940EH abstractC5940EHMo56832Sg = this.f63865tN.YFl(yFl.YFl(this.YFl).m56831Sg()).mo56832Sg();
            if (abstractC5940EHMo56832Sg == null) {
                return null;
            }
            HashMap map = new HashMap();
            C5955vc c5955vcDSW = abstractC5940EHMo56832Sg.DSW();
            if (c5955vcDSW != null) {
                for (int i3 = 0; i3 < c5955vcDSW.YFl(); i3++) {
                    String strYFl = c5955vcDSW.YFl(i3);
                    String strM56861Sg = c5955vcDSW.m56861Sg(i3);
                    map.put(strYFl, strM56861Sg);
                    if (strYFl != null && strYFl.equalsIgnoreCase("content-type")) {
                        map.put("content-type", strM56861Sg == null ? "" : strM56861Sg.toLowerCase());
                    }
                }
            }
            if (YFl.YFl(map)) {
                byte[] bArrAlY = abstractC5940EHMo56832Sg.mo56823vc().AlY();
                c5913Sg = new C5913Sg(abstractC5940EHMo56832Sg.AlY(), abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN(), map, null, abstractC5940EHMo56832Sg.mo56821Sg(), abstractC5940EHMo56832Sg.YFl());
                c5913Sg.YFl(bArrAlY);
            } else if (this.NjR) {
                byte[] bArrAlY2 = abstractC5940EHMo56832Sg.mo56823vc().AlY();
                c5913Sg = new C5913Sg(abstractC5940EHMo56832Sg.AlY(), abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN(), map, new String(bArrAlY2, YFl(YFl(abstractC5940EHMo56832Sg.mo56823vc()))), abstractC5940EHMo56832Sg.mo56821Sg(), abstractC5940EHMo56832Sg.YFl());
                c5913Sg.YFl(bArrAlY2);
            } else {
                c5913Sg = new C5913Sg(abstractC5940EHMo56832Sg.AlY(), abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN(), map, abstractC5940EHMo56832Sg.mo56823vc().mo56855Sg(), abstractC5940EHMo56832Sg.mo56821Sg(), abstractC5940EHMo56832Sg.YFl());
            }
            YFl(c5913Sg, abstractC5940EHMo56832Sg);
            return c5913Sg;
        } catch (Throwable th) {
            return new C5913Sg(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public void YFl(final com.bytedance.sdk.component.DSW.YFl.YFl yFl) {
        try {
            AbstractC5941GA.YFl yFl2 = new AbstractC5941GA.YFl();
            if (TextUtils.isEmpty(this.qsH)) {
                yFl.YFl(this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.f63867wN)) {
                yFl2.YFl(this.f63867wN);
            }
            int i3 = this.f63866vc;
            if (i3 > 0) {
                yFl2.YFl(i3);
            }
            yFl2.m56829Sg(this.qsH);
            if (this.YFl == null) {
                if (yFl != null) {
                    yFl.YFl(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                YFl(yFl2);
                yFl2.YFl((Object) m56728Sg());
                this.f63865tN.YFl(yFl2.YFl(this.YFl).m56831Sg()).YFl(new InterfaceC5954tN() { // from class: com.bytedance.sdk.component.DSW.Sg.AlY.1
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
                    public void YFl(InterfaceC5942Sg interfaceC5942Sg, AbstractC5940EH abstractC5940EH) throws IOException {
                        C5913Sg c5913Sg;
                        com.bytedance.sdk.component.DSW.YFl.YFl yFl3 = yFl;
                        if (yFl3 != null) {
                            if (abstractC5940EH == null) {
                                yFl3.YFl(AlY.this, new IOException("No response"));
                                return;
                            }
                            C5913Sg c5913Sg2 = null;
                            IOException iOException = null;
                            try {
                                HashMap map = new HashMap();
                                C5955vc c5955vcDSW = abstractC5940EH.DSW();
                                if (c5955vcDSW != null) {
                                    for (int i4 = 0; i4 < c5955vcDSW.YFl(); i4++) {
                                        String strYFl = c5955vcDSW.YFl(i4);
                                        String strM56861Sg = c5955vcDSW.m56861Sg(i4);
                                        map.put(strYFl, strM56861Sg);
                                        if (strYFl != null && strYFl.equalsIgnoreCase("content-type")) {
                                            map.put("content-type", strM56861Sg == null ? "" : strM56861Sg.toLowerCase());
                                        }
                                    }
                                }
                                try {
                                    if (YFl.YFl(map)) {
                                        byte[] bArrAlY = abstractC5940EH.mo56823vc().AlY();
                                        c5913Sg = new C5913Sg(abstractC5940EH.AlY(), abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN(), map, null, abstractC5940EH.mo56821Sg(), abstractC5940EH.YFl());
                                        c5913Sg.YFl(bArrAlY);
                                    } else if (AlY.this.NjR) {
                                        byte[] bArrAlY2 = abstractC5940EH.mo56823vc().AlY();
                                        AlY alY = AlY.this;
                                        c5913Sg = new C5913Sg(abstractC5940EH.AlY(), abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN(), map, new String(bArrAlY2, alY.YFl(alY.YFl(abstractC5940EH.mo56823vc()))), abstractC5940EH.mo56821Sg(), abstractC5940EH.YFl());
                                        c5913Sg.YFl(bArrAlY2);
                                    } else {
                                        c5913Sg = new C5913Sg(abstractC5940EH.AlY(), abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN(), map, abstractC5940EH.mo56823vc().mo56855Sg(), abstractC5940EH.mo56821Sg(), abstractC5940EH.YFl());
                                    }
                                    AlY.this.YFl(c5913Sg, abstractC5940EH);
                                } catch (Throwable th) {
                                    th = th;
                                    c5913Sg2 = c5913Sg;
                                    c5913Sg = c5913Sg2;
                                    iOException = new IOException(th);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (c5913Sg != null) {
                                yFl.YFl(AlY.this, c5913Sg);
                                return;
                            }
                            com.bytedance.sdk.component.DSW.YFl.YFl yFl4 = yFl;
                            if (!(yFl4 instanceof AbstractC5919Sg)) {
                                AlY alY2 = AlY.this;
                                if (iOException == null) {
                                    iOException = new IOException("Unexpected exception");
                                }
                                yFl4.YFl(alY2, iOException);
                                return;
                            }
                            AbstractC5919Sg abstractC5919Sg = (AbstractC5919Sg) yFl4;
                            AlY alY3 = AlY.this;
                            if (iOException == null) {
                                iOException = new IOException("Unexpected exception");
                            }
                            abstractC5919Sg.YFl(alY3, iOException, new C5913Sg(abstractC5940EH.AlY(), abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN(), null, null, abstractC5940EH.mo56821Sg(), abstractC5940EH.YFl()));
                        }
                    }

                    @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
                    public void YFl(InterfaceC5942Sg interfaceC5942Sg, IOException iOException) {
                        com.bytedance.sdk.component.DSW.YFl.YFl yFl3 = yFl;
                        if (yFl3 != null) {
                            yFl3.YFl(AlY.this, iOException);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            yFl.YFl(this, new IOException(th.getMessage()));
        }
    }

    public void YFl(String str, boolean z2) {
        if (!z2) {
            AlY(str);
        } else {
            YFl("application/json; charset=utf-8", m56723wN(str));
            m56730Sg("Content-Encoding", "gzip");
        }
    }

    public void YFl(String str, byte[] bArr) {
        this.YFl = pDU.YFl(NjR.YFl(str), bArr);
    }

    public void YFl(JSONObject jSONObject) {
        this.YFl = pDU.YFl(NjR.YFl("application/json; charset=utf-8"), jSONObject != null ? jSONObject.toString() : JsonUtils.EMPTY_JSON);
    }
}
