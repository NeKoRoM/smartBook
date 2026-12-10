package kotlin.reflect.jvm.internal.impl.incremental.components;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
public final class Position implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final Companion f177273d = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final Position f177274f = new Position(-1, -1);

    /* JADX INFO: renamed from: b */
    private final int f177275b;

    /* JADX INFO: renamed from: c */
    private final int f177276c;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Position m153318a() {
            return Position.f177274f;
        }
    }

    public Position(int i3, int i4) {
        this.f177275b = i3;
        this.f177276c = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.f177275b == position.f177275b && this.f177276c == position.f177276c;
    }

    public int hashCode() {
        return (this.f177275b * 31) + this.f177276c;
    }

    public String toString() {
        return "Position(line=" + this.f177275b + ", column=" + this.f177276c + ')';
    }
}
