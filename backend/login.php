<?php
include "conn.php";
$email=mysqli_real_escape_string($conn, strtolower(trim($_POST['email'])));
$password=$_POST['password'];
$query="SELECT * FROM `users` WHERE `users`.`email` = '$email'";
$result=mysqli_query($conn,$query);
$response=array();
$response['status']=0;
$response['msg']="Wrong email or password";
if($result)
{
    $row=mysqli_fetch_array($result);
    if($row && password_verify($password,$row['password']))
    {
        $response['status']=1;
        $response['id']=$row['id'];
        $response['name']=$row['name'];
        $response['email']=$row['email'];
        $response['role']=$row['role'];
        $response['msg']="Successfully logged in";
    }
}
echo json_encode($response);

?>
