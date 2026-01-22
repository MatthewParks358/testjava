import static java.lang.Math.*;

//I thought about doing an implementation for 3D vectors, but that will have to wait for now.
//None of this code has been tested.
public class Vector2 {
    float x, y;

    //Three different constructors
    public Vector2()
    {
        x = 0.0f;
        y = 0.0f;
    }
    public Vector2(float x, float y)
    {
        this.x = x;
        this.y = y;
    }
    //I'm not sure if constructing an instance from another instance is a good idea or not.
    public Vector2(Vector2 v)
    {
        this.x = v.x;
        this.y = v.y;
    }

    //I did some research and apparently Java does not support operator overloading for some reason?
    //These functions will have to do.
    //There are two copies of (almost) each function, one that you call on an instance and one that you call on the class.
    public void Add(Vector2 rhs)
    {
        this.x += rhs.x;
        this.y += rhs.y;
    }
    public static Vector2 Add(Vector2 lhs, Vector2 rhs)
    {
        return new Vector2(lhs.x + rhs.x, lhs.y + rhs.y);
    }

    public void Sub(Vector2 rhs)
    {
        this.x -= rhs.x;
        this.y -= rhs.y;
    }
    public static Vector2 Sub(Vector2 lhs, Vector2 rhs)
    {
        return new Vector2(lhs.x - rhs.x, lhs.y - rhs.y);
    }

    //Multiply and divide have extra overloads to deal with scalers.
    public void Mul(Vector2 rhs)
    {
        this.x *= rhs.x;
        this.y *= rhs.y;
    }
    public void Mul(float rhs)
    {
        this.x *= rhs;
        this.y *= rhs;
    }
    public static Vector2 Mul(Vector2 lhs, Vector2 rhs)
    {
        return new Vector2(lhs.x * rhs.x, lhs.y * rhs.y);
    }
    public static Vector2 Mul(Vector2 lhs, float rhs)
    {
        return new Vector2(lhs.x * rhs, lhs.y * rhs);
    }

    public void Div(Vector2 rhs)
    {
        this.x /= rhs.x;
        this.y /= rhs.y;
    }
    public void Div(float rhs)
    {
        this.x /= rhs;
        this.y /= rhs;
    }
    public static Vector2 Div(Vector2 lhs, Vector2 rhs)
    {
        return new Vector2(lhs.x / rhs.x, lhs.y / rhs.y);
    }
    public static Vector2 Div(Vector2 lhs, float rhs)
    {
        return new Vector2(lhs.x / rhs, lhs.y / rhs);
    }

    /**
     * @return The magnitude (length) of the vector
     */
    public float Mag()
    {
        //Java's math functions work with double only for some reason, so a cast to float is necessary.
        return (float)sqrt(x*x+y*y);
    }

    //The square root function is actually really slow to compute, so I've heard.
    //If you need the length squared then it's more efficient to use this function instead.
    /**
     * @return The magnitude (length) of the vector squared.
     */
    public float SqrMag()
    {
        return x*x+y*y;
    }

    /**
     * @return The dot product of the vector
     */
    public float Dot(Vector2 rhs)
    {
        return (this.x * rhs.x) + (this.y * rhs.y);
    }
    /**
     * @return The dot product of the vector
     */
    public static float Dot(Vector2 lhs, Vector2 rhs)
    {
        return (lhs.x * rhs.x) + (lhs.y * rhs.y);
    }

    //Effectively the same as calling Rotate90 twice.
    public void Negate()
    {
        this.x = -this.x;
        this.y = -this.y;
    }
    /**
     * @return A vector pointing in the opposite direction of the input vector
     */
    public static Vector2 Negate(Vector2 v)
    {
        return new Vector2(-v.x, -v.y);
    }

    public void Rotate90()
    {
        float temp = this.y;
        this.y = -this.x;
        this.x = temp;
    }
    /**
     * @return A vector rotated counterclockwise by 90 degrees
     */
    public static Vector2 Rotate90(Vector2 v)
    {
        float temp = v.y;
        return new Vector2(temp, -v.x);
    }

    /**
     * @return A vector rotated counterclockwise by x degrees
     */
    public static Vector2 Rotate(Vector2 v, float x)
    {
        double xrad = toRadians(x);
        //x = x*cos + y*sin, y = y*cos + x*sin
        return new Vector2((float)(v.x*cos(xrad) + v.y*sin(xrad)), (float)(v.y*cos(xrad) + v.x*sin(xrad)));
    }

    public void Normalize()
    {
        this.Div(this.Mag());
    }
    /**
     * @return A vector pointing in the same direction as the input vector but with a magnitude of one.
     */
    public static Vector2 Normalize(Vector2 v)
    {
        float mag = v.Mag();
        return new Vector2(Vector2.Div(v, mag));
    }
}