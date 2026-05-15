package org.anushkat.dummy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

  @RequestMapping("m")      //m is the end point
  public static String printname(){
    return "<h1>Anushka here!!</h1>";  //the returned value is seen on the ui( it can be in any format)
  }

  // @GetMapping("process-form")
  // public static String getData(@RequestParam int num1,@RequestParam int num2){
  //   int res=num1+num2;
  //   return "Result ="+res;
  // }

  @PostMapping("process-form") //data isn't visible in the url
  public static String postData(@RequestParam int num1,@RequestParam int num2){
    int res=num1+num2;
    return "Result ="+res;
  }
  
}
