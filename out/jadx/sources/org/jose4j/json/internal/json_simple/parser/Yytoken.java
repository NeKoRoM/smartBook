package org.jose4j.json.internal.json_simple.parser;

/* JADX INFO: loaded from: classes4.dex */
public class Yytoken {

    /* JADX INFO: renamed from: a */
    public int f186328a;

    /* JADX INFO: renamed from: b */
    public Object f186329b;

    public Yytoken(int i3, Object obj) {
        this.f186328a = i3;
        this.f186329b = obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        switch (this.f186328a) {
            case -1:
                sb.append("END OF FILE");
                break;
            case 0:
                sb.append("VALUE(");
                sb.append(this.f186329b);
                sb.append(")");
                break;
            case 1:
                sb.append("LEFT BRACE({)");
                break;
            case 2:
                sb.append("RIGHT BRACE(})");
                break;
            case 3:
                sb.append("LEFT SQUARE([)");
                break;
            case 4:
                sb.append("RIGHT SQUARE(])");
                break;
            case 5:
                sb.append("COMMA(,)");
                break;
            case 6:
                sb.append("COLON(:)");
                break;
        }
        return sb.toString();
    }
}
