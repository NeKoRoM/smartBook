package com.google.i18n.phonenumbers;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Phonemetadata {

    /* JADX INFO: loaded from: classes13.dex */
    public static class NumberFormat implements Externalizable {

        /* JADX INFO: renamed from: b */
        private boolean f93112b;

        /* JADX INFO: renamed from: d */
        private boolean f93114d;

        /* JADX INFO: renamed from: h */
        private boolean f93117h;

        /* JADX INFO: renamed from: j */
        private boolean f93119j;

        /* JADX INFO: renamed from: l */
        private boolean f93121l;

        /* JADX INFO: renamed from: c */
        private String f93113c = "";

        /* JADX INFO: renamed from: f */
        private String f93115f = "";

        /* JADX INFO: renamed from: g */
        private List f93116g = new ArrayList();

        /* JADX INFO: renamed from: i */
        private String f93118i = "";

        /* JADX INFO: renamed from: k */
        private boolean f93120k = false;

        /* JADX INFO: renamed from: m */
        private String f93122m = "";

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder extends NumberFormat {
        }

        /* JADX INFO: renamed from: a */
        public String m87574a() {
            return this.f93122m;
        }

        /* JADX INFO: renamed from: b */
        public String m87575b(int i3) {
            return (String) this.f93116g.get(i3);
        }

        /* JADX INFO: renamed from: c */
        public int m87576c() {
            return this.f93116g.size();
        }

        /* JADX INFO: renamed from: d */
        public String m87577d() {
            return this.f93118i;
        }

        /* JADX INFO: renamed from: e */
        public boolean m87578e() {
            return this.f93120k;
        }

        /* JADX INFO: renamed from: f */
        public String m87579f() {
            return this.f93113c;
        }

        /* JADX INFO: renamed from: g */
        public int m87580g() {
            return m87576c();
        }

        public String getFormat() {
            return this.f93115f;
        }

        /* JADX INFO: renamed from: i */
        public NumberFormat m87581i(String str) {
            this.f93121l = true;
            this.f93122m = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public NumberFormat m87582j(String str) {
            this.f93114d = true;
            this.f93115f = str;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public NumberFormat m87583k(String str) {
            this.f93117h = true;
            this.f93118i = str;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public NumberFormat m87584m(boolean z2) {
            this.f93119j = true;
            this.f93120k = z2;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public NumberFormat m87585n(String str) {
            this.f93112b = true;
            this.f93113c = str;
            return this;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            m87585n(objectInput.readUTF());
            m87582j(objectInput.readUTF());
            int i3 = objectInput.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                this.f93116g.add(objectInput.readUTF());
            }
            if (objectInput.readBoolean()) {
                m87583k(objectInput.readUTF());
            }
            if (objectInput.readBoolean()) {
                m87581i(objectInput.readUTF());
            }
            m87584m(objectInput.readBoolean());
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeUTF(this.f93113c);
            objectOutput.writeUTF(this.f93115f);
            int iM87580g = m87580g();
            objectOutput.writeInt(iM87580g);
            for (int i3 = 0; i3 < iM87580g; i3++) {
                objectOutput.writeUTF((String) this.f93116g.get(i3));
            }
            objectOutput.writeBoolean(this.f93117h);
            if (this.f93117h) {
                objectOutput.writeUTF(this.f93118i);
            }
            objectOutput.writeBoolean(this.f93121l);
            if (this.f93121l) {
                objectOutput.writeUTF(this.f93122m);
            }
            objectOutput.writeBoolean(this.f93120k);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class PhoneMetadata implements Externalizable {

        /* JADX INFO: renamed from: A */
        private boolean f93123A;

        /* JADX INFO: renamed from: C */
        private boolean f93125C;

        /* JADX INFO: renamed from: E */
        private boolean f93127E;

        /* JADX INFO: renamed from: G */
        private boolean f93129G;

        /* JADX INFO: renamed from: I */
        private boolean f93131I;

        /* JADX INFO: renamed from: K */
        private boolean f93133K;

        /* JADX INFO: renamed from: M */
        private boolean f93135M;

        /* JADX INFO: renamed from: O */
        private boolean f93137O;

        /* JADX INFO: renamed from: Q */
        private boolean f93139Q;

        /* JADX INFO: renamed from: S */
        private boolean f93141S;

        /* JADX INFO: renamed from: U */
        private boolean f93143U;

        /* JADX INFO: renamed from: W */
        private boolean f93145W;

        /* JADX INFO: renamed from: Y */
        private boolean f93147Y;

        /* JADX INFO: renamed from: a0 */
        private boolean f93149a0;

        /* JADX INFO: renamed from: b */
        private boolean f93150b;

        /* JADX INFO: renamed from: d */
        private boolean f93154d;

        /* JADX INFO: renamed from: e0 */
        private boolean f93156e0;

        /* JADX INFO: renamed from: g */
        private boolean f93159g;

        /* JADX INFO: renamed from: g0 */
        private boolean f93160g0;

        /* JADX INFO: renamed from: i */
        private boolean f93163i;

        /* JADX INFO: renamed from: i0 */
        private boolean f93164i0;

        /* JADX INFO: renamed from: k */
        private boolean f93167k;

        /* JADX INFO: renamed from: k0 */
        private boolean f93168k0;

        /* JADX INFO: renamed from: m */
        private boolean f93171m;

        /* JADX INFO: renamed from: o */
        private boolean f93173o;

        /* JADX INFO: renamed from: q */
        private boolean f93175q;

        /* JADX INFO: renamed from: s */
        private boolean f93177s;

        /* JADX INFO: renamed from: u */
        private boolean f93179u;

        /* JADX INFO: renamed from: w */
        private boolean f93181w;

        /* JADX INFO: renamed from: y */
        private boolean f93183y;

        /* JADX INFO: renamed from: c */
        private PhoneNumberDesc f93152c = null;

        /* JADX INFO: renamed from: f */
        private PhoneNumberDesc f93157f = null;

        /* JADX INFO: renamed from: h */
        private PhoneNumberDesc f93161h = null;

        /* JADX INFO: renamed from: j */
        private PhoneNumberDesc f93165j = null;

        /* JADX INFO: renamed from: l */
        private PhoneNumberDesc f93169l = null;

        /* JADX INFO: renamed from: n */
        private PhoneNumberDesc f93172n = null;

        /* JADX INFO: renamed from: p */
        private PhoneNumberDesc f93174p = null;

        /* JADX INFO: renamed from: r */
        private PhoneNumberDesc f93176r = null;

        /* JADX INFO: renamed from: t */
        private PhoneNumberDesc f93178t = null;

        /* JADX INFO: renamed from: v */
        private PhoneNumberDesc f93180v = null;

        /* JADX INFO: renamed from: x */
        private PhoneNumberDesc f93182x = null;

        /* JADX INFO: renamed from: z */
        private PhoneNumberDesc f93184z = null;

        /* JADX INFO: renamed from: B */
        private PhoneNumberDesc f93124B = null;

        /* JADX INFO: renamed from: D */
        private PhoneNumberDesc f93126D = null;

        /* JADX INFO: renamed from: F */
        private PhoneNumberDesc f93128F = null;

        /* JADX INFO: renamed from: H */
        private PhoneNumberDesc f93130H = null;

        /* JADX INFO: renamed from: J */
        private PhoneNumberDesc f93132J = null;

        /* JADX INFO: renamed from: L */
        private String f93134L = "";

        /* JADX INFO: renamed from: N */
        private int f93136N = 0;

        /* JADX INFO: renamed from: P */
        private String f93138P = "";

        /* JADX INFO: renamed from: R */
        private String f93140R = "";

        /* JADX INFO: renamed from: T */
        private String f93142T = "";

        /* JADX INFO: renamed from: V */
        private String f93144V = "";

        /* JADX INFO: renamed from: X */
        private String f93146X = "";

        /* JADX INFO: renamed from: Z */
        private String f93148Z = "";

        /* JADX INFO: renamed from: b0 */
        private boolean f93151b0 = false;

        /* JADX INFO: renamed from: c0 */
        private List f93153c0 = new ArrayList();

        /* JADX INFO: renamed from: d0 */
        private List f93155d0 = new ArrayList();

        /* JADX INFO: renamed from: f0 */
        private boolean f93158f0 = false;

        /* JADX INFO: renamed from: h0 */
        private String f93162h0 = "";

        /* JADX INFO: renamed from: j0 */
        private boolean f93166j0 = false;

        /* JADX INFO: renamed from: l0 */
        private boolean f93170l0 = false;

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder extends PhoneMetadata {
            /* JADX INFO: renamed from: k0 */
            public PhoneMetadata m87645k0() {
                return this;
            }

            @Override // com.google.i18n.phonenumbers.Phonemetadata.PhoneMetadata
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public Builder mo87596K(String str) {
                super.mo87596K(str);
                return this;
            }

            @Override // com.google.i18n.phonenumbers.Phonemetadata.PhoneMetadata
            /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
            public Builder mo87597L(String str) {
                super.mo87597L(str);
                return this;
            }
        }

        /* JADX INFO: renamed from: D */
        public static Builder m87586D() {
            return new Builder();
        }

        /* JADX INFO: renamed from: A */
        public boolean m87587A() {
            return this.f93160g0;
        }

        /* JADX INFO: renamed from: B */
        public boolean m87588B() {
            return this.f93143U;
        }

        /* JADX INFO: renamed from: C */
        public int m87589C() {
            return m87622f();
        }

        /* JADX INFO: renamed from: E */
        public int m87590E() {
            return m87633o();
        }

        /* JADX INFO: renamed from: F */
        public PhoneMetadata m87591F(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93127E = true;
            this.f93128F = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public PhoneMetadata m87592G(int i3) {
            this.f93135M = true;
            this.f93136N = i3;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public PhoneMetadata m87593H(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93181w = true;
            this.f93182x = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public PhoneMetadata m87594I(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93154d = true;
            this.f93157f = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public PhoneMetadata m87595J(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93150b = true;
            this.f93152c = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public PhoneMetadata mo87596K(String str) {
            this.f93133K = true;
            this.f93134L = str;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public PhoneMetadata mo87597L(String str) {
            this.f93137O = true;
            this.f93138P = str;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public PhoneMetadata m87598M(String str) {
            this.f93160g0 = true;
            this.f93162h0 = str;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public PhoneMetadata m87599N(boolean z2) {
            this.f93164i0 = true;
            this.f93166j0 = z2;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public PhoneMetadata m87600O(boolean z2) {
            this.f93156e0 = true;
            this.f93158f0 = z2;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public PhoneMetadata m87601P(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93159g = true;
            this.f93161h = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public PhoneMetadata m87602Q(boolean z2) {
            this.f93168k0 = true;
            this.f93170l0 = z2;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public PhoneMetadata m87603R(String str) {
            this.f93141S = true;
            this.f93142T = str;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public PhoneMetadata m87604S(String str) {
            this.f93145W = true;
            this.f93146X = str;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public PhoneMetadata m87605T(String str) {
            this.f93147Y = true;
            this.f93148Z = str;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public PhoneMetadata m87606U(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93131I = true;
            this.f93132J = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public PhoneMetadata m87607V(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93177s = true;
            this.f93178t = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public PhoneMetadata m87608W(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93173o = true;
            this.f93174p = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public PhoneMetadata m87609X(String str) {
            this.f93143U = true;
            this.f93144V = str;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public PhoneMetadata m87610Y(String str) {
            this.f93139Q = true;
            this.f93140R = str;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public PhoneMetadata m87611Z(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93167k = true;
            this.f93169l = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public int m87612a() {
            return this.f93136N;
        }

        /* JADX INFO: renamed from: a0 */
        public PhoneMetadata m87613a0(boolean z2) {
            this.f93149a0 = true;
            this.f93151b0 = z2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public PhoneNumberDesc m87614b() {
            return this.f93157f;
        }

        /* JADX INFO: renamed from: b0 */
        public PhoneMetadata m87615b0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93171m = true;
            this.f93172n = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public PhoneNumberDesc m87616c() {
            return this.f93152c;
        }

        /* JADX INFO: renamed from: c0 */
        public PhoneMetadata m87617c0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93123A = true;
            this.f93124B = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public String m87618d() {
            return this.f93134L;
        }

        /* JADX INFO: renamed from: d0 */
        public PhoneMetadata m87619d0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93129G = true;
            this.f93130H = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public String m87620e() {
            return this.f93138P;
        }

        /* JADX INFO: renamed from: e0 */
        public PhoneMetadata m87621e0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93125C = true;
            this.f93126D = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public int m87622f() {
            return this.f93155d0.size();
        }

        /* JADX INFO: renamed from: f0 */
        public PhoneMetadata m87623f0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93163i = true;
            this.f93165j = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public List m87624g() {
            return this.f93155d0;
        }

        /* JADX INFO: renamed from: g0 */
        public PhoneMetadata m87625g0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93179u = true;
            this.f93180v = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public String m87626i() {
            return this.f93162h0;
        }

        /* JADX INFO: renamed from: i0 */
        public PhoneMetadata m87627i0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93183y = true;
            this.f93184z = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public PhoneNumberDesc m87628j() {
            return this.f93161h;
        }

        /* JADX INFO: renamed from: j0 */
        public PhoneMetadata m87629j0(PhoneNumberDesc phoneNumberDesc) {
            phoneNumberDesc.getClass();
            this.f93175q = true;
            this.f93176r = phoneNumberDesc;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public String m87630k() {
            return this.f93142T;
        }

        /* JADX INFO: renamed from: m */
        public String m87631m() {
            return this.f93146X;
        }

        /* JADX INFO: renamed from: n */
        public String m87632n() {
            return this.f93148Z;
        }

        /* JADX INFO: renamed from: o */
        public int m87633o() {
            return this.f93153c0.size();
        }

        /* JADX INFO: renamed from: p */
        public List m87634p() {
            return this.f93153c0;
        }

        /* JADX INFO: renamed from: q */
        public PhoneNumberDesc m87635q() {
            return this.f93178t;
        }

        /* JADX INFO: renamed from: r */
        public PhoneNumberDesc m87636r() {
            return this.f93174p;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc = new PhoneNumberDesc();
                phoneNumberDesc.readExternal(objectInput);
                m87595J(phoneNumberDesc);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc2 = new PhoneNumberDesc();
                phoneNumberDesc2.readExternal(objectInput);
                m87594I(phoneNumberDesc2);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc3 = new PhoneNumberDesc();
                phoneNumberDesc3.readExternal(objectInput);
                m87601P(phoneNumberDesc3);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc4 = new PhoneNumberDesc();
                phoneNumberDesc4.readExternal(objectInput);
                m87623f0(phoneNumberDesc4);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc5 = new PhoneNumberDesc();
                phoneNumberDesc5.readExternal(objectInput);
                m87611Z(phoneNumberDesc5);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc6 = new PhoneNumberDesc();
                phoneNumberDesc6.readExternal(objectInput);
                m87615b0(phoneNumberDesc6);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc7 = new PhoneNumberDesc();
                phoneNumberDesc7.readExternal(objectInput);
                m87608W(phoneNumberDesc7);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc8 = new PhoneNumberDesc();
                phoneNumberDesc8.readExternal(objectInput);
                m87629j0(phoneNumberDesc8);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc9 = new PhoneNumberDesc();
                phoneNumberDesc9.readExternal(objectInput);
                m87607V(phoneNumberDesc9);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc10 = new PhoneNumberDesc();
                phoneNumberDesc10.readExternal(objectInput);
                m87625g0(phoneNumberDesc10);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc11 = new PhoneNumberDesc();
                phoneNumberDesc11.readExternal(objectInput);
                m87593H(phoneNumberDesc11);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc12 = new PhoneNumberDesc();
                phoneNumberDesc12.readExternal(objectInput);
                m87627i0(phoneNumberDesc12);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc13 = new PhoneNumberDesc();
                phoneNumberDesc13.readExternal(objectInput);
                m87617c0(phoneNumberDesc13);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc14 = new PhoneNumberDesc();
                phoneNumberDesc14.readExternal(objectInput);
                m87621e0(phoneNumberDesc14);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc15 = new PhoneNumberDesc();
                phoneNumberDesc15.readExternal(objectInput);
                m87591F(phoneNumberDesc15);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc16 = new PhoneNumberDesc();
                phoneNumberDesc16.readExternal(objectInput);
                m87619d0(phoneNumberDesc16);
            }
            if (objectInput.readBoolean()) {
                PhoneNumberDesc phoneNumberDesc17 = new PhoneNumberDesc();
                phoneNumberDesc17.readExternal(objectInput);
                m87606U(phoneNumberDesc17);
            }
            mo87596K(objectInput.readUTF());
            m87592G(objectInput.readInt());
            mo87597L(objectInput.readUTF());
            if (objectInput.readBoolean()) {
                m87610Y(objectInput.readUTF());
            }
            if (objectInput.readBoolean()) {
                m87603R(objectInput.readUTF());
            }
            if (objectInput.readBoolean()) {
                m87609X(objectInput.readUTF());
            }
            if (objectInput.readBoolean()) {
                m87604S(objectInput.readUTF());
            }
            if (objectInput.readBoolean()) {
                m87605T(objectInput.readUTF());
            }
            m87613a0(objectInput.readBoolean());
            int i3 = objectInput.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                NumberFormat numberFormat = new NumberFormat();
                numberFormat.readExternal(objectInput);
                this.f93153c0.add(numberFormat);
            }
            int i5 = objectInput.readInt();
            for (int i6 = 0; i6 < i5; i6++) {
                NumberFormat numberFormat2 = new NumberFormat();
                numberFormat2.readExternal(objectInput);
                this.f93155d0.add(numberFormat2);
            }
            m87600O(objectInput.readBoolean());
            if (objectInput.readBoolean()) {
                m87598M(objectInput.readUTF());
            }
            m87599N(objectInput.readBoolean());
            m87602Q(objectInput.readBoolean());
        }

        /* JADX INFO: renamed from: s */
        public String m87637s() {
            return this.f93144V;
        }

        /* JADX INFO: renamed from: t */
        public PhoneNumberDesc m87638t() {
            return this.f93169l;
        }

        /* JADX INFO: renamed from: u */
        public boolean m87639u() {
            return this.f93151b0;
        }

        /* JADX INFO: renamed from: v */
        public PhoneNumberDesc m87640v() {
            return this.f93172n;
        }

        /* JADX INFO: renamed from: w */
        public PhoneNumberDesc m87641w() {
            return this.f93165j;
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeBoolean(this.f93150b);
            if (this.f93150b) {
                this.f93152c.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93154d);
            if (this.f93154d) {
                this.f93157f.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93159g);
            if (this.f93159g) {
                this.f93161h.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93163i);
            if (this.f93163i) {
                this.f93165j.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93167k);
            if (this.f93167k) {
                this.f93169l.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93171m);
            if (this.f93171m) {
                this.f93172n.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93173o);
            if (this.f93173o) {
                this.f93174p.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93175q);
            if (this.f93175q) {
                this.f93176r.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93177s);
            if (this.f93177s) {
                this.f93178t.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93179u);
            if (this.f93179u) {
                this.f93180v.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93181w);
            if (this.f93181w) {
                this.f93182x.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93183y);
            if (this.f93183y) {
                this.f93184z.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93123A);
            if (this.f93123A) {
                this.f93124B.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93125C);
            if (this.f93125C) {
                this.f93126D.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93127E);
            if (this.f93127E) {
                this.f93128F.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93129G);
            if (this.f93129G) {
                this.f93130H.writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93131I);
            if (this.f93131I) {
                this.f93132J.writeExternal(objectOutput);
            }
            objectOutput.writeUTF(this.f93134L);
            objectOutput.writeInt(this.f93136N);
            objectOutput.writeUTF(this.f93138P);
            objectOutput.writeBoolean(this.f93139Q);
            if (this.f93139Q) {
                objectOutput.writeUTF(this.f93140R);
            }
            objectOutput.writeBoolean(this.f93141S);
            if (this.f93141S) {
                objectOutput.writeUTF(this.f93142T);
            }
            objectOutput.writeBoolean(this.f93143U);
            if (this.f93143U) {
                objectOutput.writeUTF(this.f93144V);
            }
            objectOutput.writeBoolean(this.f93145W);
            if (this.f93145W) {
                objectOutput.writeUTF(this.f93146X);
            }
            objectOutput.writeBoolean(this.f93147Y);
            if (this.f93147Y) {
                objectOutput.writeUTF(this.f93148Z);
            }
            objectOutput.writeBoolean(this.f93151b0);
            int iM87590E = m87590E();
            objectOutput.writeInt(iM87590E);
            for (int i3 = 0; i3 < iM87590E; i3++) {
                ((NumberFormat) this.f93153c0.get(i3)).writeExternal(objectOutput);
            }
            int iM87589C = m87589C();
            objectOutput.writeInt(iM87589C);
            for (int i4 = 0; i4 < iM87589C; i4++) {
                ((NumberFormat) this.f93155d0.get(i4)).writeExternal(objectOutput);
            }
            objectOutput.writeBoolean(this.f93158f0);
            objectOutput.writeBoolean(this.f93160g0);
            if (this.f93160g0) {
                objectOutput.writeUTF(this.f93162h0);
            }
            objectOutput.writeBoolean(this.f93166j0);
            objectOutput.writeBoolean(this.f93170l0);
        }

        /* JADX INFO: renamed from: x */
        public PhoneNumberDesc m87642x() {
            return this.f93180v;
        }

        /* JADX INFO: renamed from: y */
        public PhoneNumberDesc m87643y() {
            return this.f93184z;
        }

        /* JADX INFO: renamed from: z */
        public PhoneNumberDesc m87644z() {
            return this.f93176r;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class PhoneMetadataCollection implements Externalizable {

        /* JADX INFO: renamed from: b */
        private List f93185b = new ArrayList();

        /* JADX INFO: loaded from: classes11.dex */
        public static final class Builder extends PhoneMetadataCollection {
        }

        /* JADX INFO: renamed from: a */
        public int m87648a() {
            return this.f93185b.size();
        }

        /* JADX INFO: renamed from: b */
        public List m87649b() {
            return this.f93185b;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            int i3 = objectInput.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                PhoneMetadata phoneMetadata = new PhoneMetadata();
                phoneMetadata.readExternal(objectInput);
                this.f93185b.add(phoneMetadata);
            }
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            int iM87648a = m87648a();
            objectOutput.writeInt(iM87648a);
            for (int i3 = 0; i3 < iM87648a; i3++) {
                ((PhoneMetadata) this.f93185b.get(i3)).writeExternal(objectOutput);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class PhoneNumberDesc implements Externalizable {

        /* JADX INFO: renamed from: b */
        private boolean f93186b;

        /* JADX INFO: renamed from: g */
        private boolean f93190g;

        /* JADX INFO: renamed from: c */
        private String f93187c = "";

        /* JADX INFO: renamed from: d */
        private List f93188d = new ArrayList();

        /* JADX INFO: renamed from: f */
        private List f93189f = new ArrayList();

        /* JADX INFO: renamed from: h */
        private String f93191h = "";

        /* JADX INFO: loaded from: classes.dex */
        public static final class Builder extends PhoneNumberDesc {
        }

        /* JADX INFO: renamed from: a */
        public String m87650a() {
            return this.f93187c;
        }

        /* JADX INFO: renamed from: b */
        public int m87651b(int i3) {
            return ((Integer) this.f93188d.get(i3)).intValue();
        }

        /* JADX INFO: renamed from: c */
        public int m87652c() {
            return this.f93188d.size();
        }

        /* JADX INFO: renamed from: d */
        public List m87653d() {
            return this.f93188d;
        }

        /* JADX INFO: renamed from: e */
        public int m87654e() {
            return this.f93189f.size();
        }

        /* JADX INFO: renamed from: f */
        public List m87655f() {
            return this.f93189f;
        }

        /* JADX INFO: renamed from: g */
        public PhoneNumberDesc m87656g(String str) {
            this.f93190g = true;
            this.f93191h = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public PhoneNumberDesc m87657i(String str) {
            this.f93186b = true;
            this.f93187c = str;
            return this;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readBoolean()) {
                m87657i(objectInput.readUTF());
            }
            int i3 = objectInput.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                this.f93188d.add(Integer.valueOf(objectInput.readInt()));
            }
            int i5 = objectInput.readInt();
            for (int i6 = 0; i6 < i5; i6++) {
                this.f93189f.add(Integer.valueOf(objectInput.readInt()));
            }
            if (objectInput.readBoolean()) {
                m87656g(objectInput.readUTF());
            }
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeBoolean(this.f93186b);
            if (this.f93186b) {
                objectOutput.writeUTF(this.f93187c);
            }
            int iM87652c = m87652c();
            objectOutput.writeInt(iM87652c);
            for (int i3 = 0; i3 < iM87652c; i3++) {
                objectOutput.writeInt(((Integer) this.f93188d.get(i3)).intValue());
            }
            int iM87654e = m87654e();
            objectOutput.writeInt(iM87654e);
            for (int i4 = 0; i4 < iM87654e; i4++) {
                objectOutput.writeInt(((Integer) this.f93189f.get(i4)).intValue());
            }
            objectOutput.writeBoolean(this.f93190g);
            if (this.f93190g) {
                objectOutput.writeUTF(this.f93191h);
            }
        }
    }
}
