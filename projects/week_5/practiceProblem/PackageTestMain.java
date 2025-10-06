package com.company.main;

import com.company.security.AccessModifierDemo;

public class PackageTestMain {
    public static void main(String[] args) {
        AccessModifierDemo obj = new AccessModifierDemo(7,"cross",10.0,true);
        System.out.println(obj.publicField);
        obj.publicMethod();
    }
}
package com.company.extended;

import com.company.security.AccessModifierDemo;

public class ExtendedDemo extends AccessModifierDemo {
    public ExtendedDemo(int p,String d,double pr,boolean pub) {
        super(p,d,pr,pub);
    }
    public void testInheritedAccess() {
        System.out.println(protectedField);
        System.out.println(publicField);
        protectedMethod();
        publicMethod();
    }
    @Override
    protected void protectedMethod() {
        System.out.println("Protected method overridden");
    }
    public static void main(String[] args) {
        ExtendedDemo child = new ExtendedDemo(3,"ext",6.6,true);
        child.testInheritedAccess();
        AccessModifierDemo parent = new AccessModifierDemo(2,"base",5.5,true);
        parent.publicMethod();
    }
}
