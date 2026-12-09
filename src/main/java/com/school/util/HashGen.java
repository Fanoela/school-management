package com.school.util;

import org.mindrot.jbcrypt.*;

public class HashGen {
	public static void main(String[] args)
	{
		System.out.println(BCrypt.hashpw("changeme", BCrypt.gensalt()));
	}
}
