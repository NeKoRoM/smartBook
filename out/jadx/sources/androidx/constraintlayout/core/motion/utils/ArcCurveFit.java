package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public class ArcCurveFit extends CurveFit {

    /* JADX INFO: renamed from: a */
    private final double[] f32396a;

    /* JADX INFO: renamed from: b */
    Arc[] f32397b;

    /* JADX INFO: renamed from: c */
    private boolean f32398c = true;

    private static class Arc {

        /* JADX INFO: renamed from: s */
        private static double[] f32399s = new double[91];

        /* JADX INFO: renamed from: a */
        double[] f32400a;

        /* JADX INFO: renamed from: b */
        double f32401b;

        /* JADX INFO: renamed from: c */
        double f32402c;

        /* JADX INFO: renamed from: d */
        double f32403d;

        /* JADX INFO: renamed from: e */
        double f32404e;

        /* JADX INFO: renamed from: f */
        double f32405f;

        /* JADX INFO: renamed from: g */
        double f32406g;

        /* JADX INFO: renamed from: h */
        double f32407h;

        /* JADX INFO: renamed from: i */
        double f32408i;

        /* JADX INFO: renamed from: j */
        double f32409j;

        /* JADX INFO: renamed from: k */
        double f32410k;

        /* JADX INFO: renamed from: l */
        double f32411l;

        /* JADX INFO: renamed from: m */
        double f32412m;

        /* JADX INFO: renamed from: n */
        double f32413n;

        /* JADX INFO: renamed from: o */
        double f32414o;

        /* JADX INFO: renamed from: p */
        double f32415p;

        /* JADX INFO: renamed from: q */
        boolean f32416q;

        /* JADX INFO: renamed from: r */
        boolean f32417r;

        Arc(int i3, double d3, double d4, double d5, double d6, double d7, double d8) {
            this.f32417r = false;
            double d9 = d7 - d5;
            double d10 = d8 - d6;
            if (i3 == 1) {
                this.f32416q = true;
            } else if (i3 == 4) {
                this.f32416q = d10 > 0.0d;
            } else if (i3 != 5) {
                this.f32416q = false;
            } else {
                this.f32416q = d10 < 0.0d;
            }
            this.f32402c = d3;
            this.f32403d = d4;
            this.f32408i = 1.0d / (d4 - d3);
            if (3 == i3) {
                this.f32417r = true;
            }
            if (!this.f32417r && Math.abs(d9) >= 0.001d && Math.abs(d10) >= 0.001d) {
                this.f32400a = new double[101];
                boolean z2 = this.f32416q;
                this.f32409j = d9 * ((double) (z2 ? -1 : 1));
                this.f32410k = d10 * ((double) (z2 ? 1 : -1));
                this.f32411l = z2 ? d7 : d5;
                this.f32412m = z2 ? d6 : d8;
                m24634a(d5, d6, d7, d8);
                this.f32413n = this.f32401b * this.f32408i;
                return;
            }
            this.f32417r = true;
            this.f32404e = d5;
            this.f32405f = d7;
            this.f32406g = d6;
            this.f32407h = d8;
            double dHypot = Math.hypot(d10, d9);
            this.f32401b = dHypot;
            this.f32413n = dHypot * this.f32408i;
            double d11 = this.f32403d;
            double d12 = this.f32402c;
            this.f32411l = d9 / (d11 - d12);
            this.f32412m = d10 / (d11 - d12);
        }

        /* JADX INFO: renamed from: a */
        private void m24634a(double d3, double d4, double d5, double d6) {
            double dHypot;
            double d7 = d5 - d3;
            double d8 = d4 - d6;
            int i3 = 0;
            double d9 = 0.0d;
            double d10 = 0.0d;
            double d11 = 0.0d;
            while (true) {
                double[] dArr = f32399s;
                if (i3 >= dArr.length) {
                    break;
                }
                double d12 = d9;
                double radians = Math.toRadians((((double) i3) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d7;
                double dCos = Math.cos(radians) * d8;
                if (i3 > 0) {
                    dHypot = Math.hypot(dSin - d10, dCos - d11) + d12;
                    f32399s[i3] = dHypot;
                } else {
                    dHypot = d12;
                }
                i3++;
                d11 = dCos;
                d9 = dHypot;
                d10 = dSin;
            }
            double d13 = d9;
            this.f32401b = d13;
            int i4 = 0;
            while (true) {
                double[] dArr2 = f32399s;
                if (i4 >= dArr2.length) {
                    break;
                }
                dArr2[i4] = dArr2[i4] / d13;
                i4++;
            }
            int i5 = 0;
            while (true) {
                double[] dArr3 = this.f32400a;
                if (i5 >= dArr3.length) {
                    return;
                }
                double length = ((double) i5) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(f32399s, length);
                if (iBinarySearch >= 0) {
                    this.f32400a[i5] = ((double) iBinarySearch) / ((double) (f32399s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f32400a[i5] = 0.0d;
                } else {
                    int i6 = -iBinarySearch;
                    int i7 = i6 - 2;
                    double[] dArr4 = f32399s;
                    double d14 = dArr4[i7];
                    this.f32400a[i5] = (((double) i7) + ((length - d14) / (dArr4[i6 - 1] - d14))) / ((double) (dArr4.length - 1));
                }
                i5++;
            }
        }

        /* JADX INFO: renamed from: b */
        double m24635b() {
            double d3 = this.f32409j * this.f32415p;
            double dHypot = this.f32413n / Math.hypot(d3, (-this.f32410k) * this.f32414o);
            if (this.f32416q) {
                d3 = -d3;
            }
            return d3 * dHypot;
        }

        /* JADX INFO: renamed from: c */
        double m24636c() {
            double d3 = this.f32409j * this.f32415p;
            double d4 = (-this.f32410k) * this.f32414o;
            double dHypot = this.f32413n / Math.hypot(d3, d4);
            return this.f32416q ? (-d4) * dHypot : d4 * dHypot;
        }

        /* JADX INFO: renamed from: d */
        public double m24637d(double d3) {
            return this.f32411l;
        }

        /* JADX INFO: renamed from: e */
        public double m24638e(double d3) {
            return this.f32412m;
        }

        /* JADX INFO: renamed from: f */
        public double m24639f(double d3) {
            double d4 = (d3 - this.f32402c) * this.f32408i;
            double d5 = this.f32404e;
            return d5 + (d4 * (this.f32405f - d5));
        }

        /* JADX INFO: renamed from: g */
        public double m24640g(double d3) {
            double d4 = (d3 - this.f32402c) * this.f32408i;
            double d5 = this.f32406g;
            return d5 + (d4 * (this.f32407h - d5));
        }

        /* JADX INFO: renamed from: h */
        double m24641h() {
            return this.f32411l + (this.f32409j * this.f32414o);
        }

        /* JADX INFO: renamed from: i */
        double m24642i() {
            return this.f32412m + (this.f32410k * this.f32415p);
        }

        /* JADX INFO: renamed from: j */
        double m24643j(double d3) {
            if (d3 <= 0.0d) {
                return 0.0d;
            }
            if (d3 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f32400a;
            double length = d3 * ((double) (dArr.length - 1));
            int i3 = (int) length;
            double d4 = length - ((double) i3);
            double d5 = dArr[i3];
            return d5 + (d4 * (dArr[i3 + 1] - d5));
        }

        /* JADX INFO: renamed from: k */
        void m24644k(double d3) {
            double dM24643j = m24643j((this.f32416q ? this.f32403d - d3 : d3 - this.f32402c) * this.f32408i) * 1.5707963267948966d;
            this.f32414o = Math.sin(dM24643j);
            this.f32415p = Math.cos(dM24643j);
        }
    }

    public ArcCurveFit(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f32396a = dArr;
        this.f32397b = new Arc[dArr.length - 1];
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            Arc[] arcArr = this.f32397b;
            if (i3 >= arcArr.length) {
                return;
            }
            int i6 = iArr[i3];
            if (i6 == 0) {
                i5 = 3;
            } else if (i6 == 1) {
                i4 = 1;
                i5 = 1;
            } else if (i6 == 2) {
                i4 = 2;
                i5 = 2;
            } else if (i6 == 3) {
                i4 = i4 == 1 ? 2 : 1;
                i5 = i4;
            } else if (i6 == 4) {
                i5 = 4;
            } else if (i6 == 5) {
                i5 = 5;
            }
            double d3 = dArr[i3];
            int i7 = i3 + 1;
            double d4 = dArr[i7];
            double[] dArr3 = dArr2[i3];
            double d5 = dArr3[0];
            double d6 = dArr3[1];
            double[] dArr4 = dArr2[i7];
            arcArr[i3] = new Arc(i5, d3, d4, d5, d6, dArr4[0], dArr4[1]);
            i3 = i7;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: c */
    public double mo24628c(double d3, int i3) {
        double dM24640g;
        double dM24638e;
        double dM24642i;
        double dM24636c;
        double dM24640g2;
        double dM24638e2;
        int i4 = 0;
        if (this.f32398c) {
            Arc[] arcArr = this.f32397b;
            Arc arc = arcArr[0];
            double d4 = arc.f32402c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (arc.f32417r) {
                    if (i3 == 0) {
                        dM24640g2 = arc.m24639f(d4);
                        dM24638e2 = this.f32397b[0].m24637d(d4);
                    } else {
                        dM24640g2 = arc.m24640g(d4);
                        dM24638e2 = this.f32397b[0].m24638e(d4);
                    }
                    return dM24640g2 + (d5 * dM24638e2);
                }
                arc.m24644k(d4);
                if (i3 == 0) {
                    dM24642i = this.f32397b[0].m24641h();
                    dM24636c = this.f32397b[0].m24635b();
                } else {
                    dM24642i = this.f32397b[0].m24642i();
                    dM24636c = this.f32397b[0].m24636c();
                }
                return dM24642i + (d5 * dM24636c);
            }
            if (d3 > arcArr[arcArr.length - 1].f32403d) {
                double d6 = arcArr[arcArr.length - 1].f32403d;
                double d7 = d3 - d6;
                int length = arcArr.length - 1;
                if (i3 == 0) {
                    dM24640g = arcArr[length].m24639f(d6);
                    dM24638e = this.f32397b[length].m24637d(d6);
                } else {
                    dM24640g = arcArr[length].m24640g(d6);
                    dM24638e = this.f32397b[length].m24638e(d6);
                }
                return dM24640g + (d7 * dM24638e);
            }
        } else {
            Arc[] arcArr2 = this.f32397b;
            double d8 = arcArr2[0].f32402c;
            if (d3 < d8) {
                d3 = d8;
            } else if (d3 > arcArr2[arcArr2.length - 1].f32403d) {
                d3 = arcArr2[arcArr2.length - 1].f32403d;
            }
        }
        while (true) {
            Arc[] arcArr3 = this.f32397b;
            if (i4 >= arcArr3.length) {
                return Double.NaN;
            }
            Arc arc2 = arcArr3[i4];
            if (d3 <= arc2.f32403d) {
                if (arc2.f32417r) {
                    return i3 == 0 ? arc2.m24639f(d3) : arc2.m24640g(d3);
                }
                arc2.m24644k(d3);
                return i3 == 0 ? this.f32397b[i4].m24641h() : this.f32397b[i4].m24642i();
            }
            i4++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: d */
    public void mo24629d(double d3, double[] dArr) {
        if (this.f32398c) {
            Arc[] arcArr = this.f32397b;
            Arc arc = arcArr[0];
            double d4 = arc.f32402c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (arc.f32417r) {
                    dArr[0] = arc.m24639f(d4) + (this.f32397b[0].m24637d(d4) * d5);
                    dArr[1] = this.f32397b[0].m24640g(d4) + (d5 * this.f32397b[0].m24638e(d4));
                    return;
                } else {
                    arc.m24644k(d4);
                    dArr[0] = this.f32397b[0].m24641h() + (this.f32397b[0].m24635b() * d5);
                    dArr[1] = this.f32397b[0].m24642i() + (d5 * this.f32397b[0].m24636c());
                    return;
                }
            }
            if (d3 > arcArr[arcArr.length - 1].f32403d) {
                double d6 = arcArr[arcArr.length - 1].f32403d;
                double d7 = d3 - d6;
                int length = arcArr.length - 1;
                Arc arc2 = arcArr[length];
                if (arc2.f32417r) {
                    dArr[0] = arc2.m24639f(d6) + (this.f32397b[length].m24637d(d6) * d7);
                    dArr[1] = this.f32397b[length].m24640g(d6) + (d7 * this.f32397b[length].m24638e(d6));
                    return;
                } else {
                    arc2.m24644k(d3);
                    dArr[0] = this.f32397b[length].m24641h() + (this.f32397b[length].m24635b() * d7);
                    dArr[1] = this.f32397b[length].m24642i() + (d7 * this.f32397b[length].m24636c());
                    return;
                }
            }
        } else {
            Arc[] arcArr2 = this.f32397b;
            double d8 = arcArr2[0].f32402c;
            if (d3 < d8) {
                d3 = d8;
            }
            if (d3 > arcArr2[arcArr2.length - 1].f32403d) {
                d3 = arcArr2[arcArr2.length - 1].f32403d;
            }
        }
        int i3 = 0;
        while (true) {
            Arc[] arcArr3 = this.f32397b;
            if (i3 >= arcArr3.length) {
                return;
            }
            Arc arc3 = arcArr3[i3];
            if (d3 <= arc3.f32403d) {
                if (arc3.f32417r) {
                    dArr[0] = arc3.m24639f(d3);
                    dArr[1] = this.f32397b[i3].m24640g(d3);
                    return;
                } else {
                    arc3.m24644k(d3);
                    dArr[0] = this.f32397b[i3].m24641h();
                    dArr[1] = this.f32397b[i3].m24642i();
                    return;
                }
            }
            i3++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: e */
    public void mo24630e(double d3, float[] fArr) {
        if (this.f32398c) {
            Arc[] arcArr = this.f32397b;
            Arc arc = arcArr[0];
            double d4 = arc.f32402c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (arc.f32417r) {
                    fArr[0] = (float) (arc.m24639f(d4) + (this.f32397b[0].m24637d(d4) * d5));
                    fArr[1] = (float) (this.f32397b[0].m24640g(d4) + (d5 * this.f32397b[0].m24638e(d4)));
                    return;
                } else {
                    arc.m24644k(d4);
                    fArr[0] = (float) (this.f32397b[0].m24641h() + (this.f32397b[0].m24635b() * d5));
                    fArr[1] = (float) (this.f32397b[0].m24642i() + (d5 * this.f32397b[0].m24636c()));
                    return;
                }
            }
            if (d3 > arcArr[arcArr.length - 1].f32403d) {
                double d6 = arcArr[arcArr.length - 1].f32403d;
                double d7 = d3 - d6;
                int length = arcArr.length - 1;
                Arc arc2 = arcArr[length];
                if (arc2.f32417r) {
                    fArr[0] = (float) (arc2.m24639f(d6) + (this.f32397b[length].m24637d(d6) * d7));
                    fArr[1] = (float) (this.f32397b[length].m24640g(d6) + (d7 * this.f32397b[length].m24638e(d6)));
                    return;
                } else {
                    arc2.m24644k(d3);
                    fArr[0] = (float) this.f32397b[length].m24641h();
                    fArr[1] = (float) this.f32397b[length].m24642i();
                    return;
                }
            }
        } else {
            Arc[] arcArr2 = this.f32397b;
            double d8 = arcArr2[0].f32402c;
            if (d3 < d8) {
                d3 = d8;
            } else if (d3 > arcArr2[arcArr2.length - 1].f32403d) {
                d3 = arcArr2[arcArr2.length - 1].f32403d;
            }
        }
        int i3 = 0;
        while (true) {
            Arc[] arcArr3 = this.f32397b;
            if (i3 >= arcArr3.length) {
                return;
            }
            Arc arc3 = arcArr3[i3];
            if (d3 <= arc3.f32403d) {
                if (arc3.f32417r) {
                    fArr[0] = (float) arc3.m24639f(d3);
                    fArr[1] = (float) this.f32397b[i3].m24640g(d3);
                    return;
                } else {
                    arc3.m24644k(d3);
                    fArr[0] = (float) this.f32397b[i3].m24641h();
                    fArr[1] = (float) this.f32397b[i3].m24642i();
                    return;
                }
            }
            i3++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: f */
    public double mo24631f(double d3, int i3) {
        Arc[] arcArr = this.f32397b;
        int i4 = 0;
        double d4 = arcArr[0].f32402c;
        if (d3 < d4) {
            d3 = d4;
        }
        if (d3 > arcArr[arcArr.length - 1].f32403d) {
            d3 = arcArr[arcArr.length - 1].f32403d;
        }
        while (true) {
            Arc[] arcArr2 = this.f32397b;
            if (i4 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i4];
            if (d3 <= arc.f32403d) {
                if (arc.f32417r) {
                    return i3 == 0 ? arc.m24637d(d3) : arc.m24638e(d3);
                }
                arc.m24644k(d3);
                return i3 == 0 ? this.f32397b[i4].m24635b() : this.f32397b[i4].m24636c();
            }
            i4++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: g */
    public void mo24632g(double d3, double[] dArr) {
        Arc[] arcArr = this.f32397b;
        double d4 = arcArr[0].f32402c;
        if (d3 < d4) {
            d3 = d4;
        } else if (d3 > arcArr[arcArr.length - 1].f32403d) {
            d3 = arcArr[arcArr.length - 1].f32403d;
        }
        int i3 = 0;
        while (true) {
            Arc[] arcArr2 = this.f32397b;
            if (i3 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i3];
            if (d3 <= arc.f32403d) {
                if (arc.f32417r) {
                    dArr[0] = arc.m24637d(d3);
                    dArr[1] = this.f32397b[i3].m24638e(d3);
                    return;
                } else {
                    arc.m24644k(d3);
                    dArr[0] = this.f32397b[i3].m24635b();
                    dArr[1] = this.f32397b[i3].m24636c();
                    return;
                }
            }
            i3++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: h */
    public double[] mo24633h() {
        return this.f32396a;
    }
}
