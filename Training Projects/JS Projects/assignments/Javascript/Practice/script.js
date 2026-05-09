
// // alert("Hello")

// console.log("Hello!! Javascript...")

// age = 25;

// console.log(age)
// console.log(typeof(age))


// var n1 = 10;
// let n2 = 20;

// const num  = 5;
// console.log(num)

// let a = 10;
// {
//     var a = 11;
//     console.log(a);
    
// }



// let first_name = "Vrunda"
// let last_name = 'vrunda'

// console.log(first_name);
// console.log(last_name);

// console.log(first_name[1].toLowerCase());

// console.log(first_name.toUpperCase());


// let fullname = "Vrunda chavda"

// console.log(fullname.slice(2 ,-1))  
// // 2 , 3 ,4 (5 is excluding)

// console.log(fullname.indexOf('c'))

// console.log(fullname.substring(2 ,-1))  


// const title = "Programming in Java"
// const author = "ABC"
// const year = 2000
// let result = "The book called " + title + " is written by " + author + year;

// console.log(result);

// // template string
// let temp = `the book called ${title} is written by ${author} on ${year}`;

// console.log(temp);



// let players = ['Saurav' , 'Sachin' , "VVS" , "Yuvraj" , 20 , 3.5 , true]

// console.log(players);

// console.log(players.indexOf('Sachin'));
// console.log(players.join('-'));


// let n = 25;

// console.log(n == 25);
// console.log(n == '25');

// console.log(n === '25');


// function hello(){
//     console.log("Hello JS");
    
// }

// hello();

// function expression
// const hello = function(){
//     console.log("HELLO");
// }

// hello();

//arrow functions

// const hello = () => { 
//     console.log("hii");

// }
// hello();

// function isPrime(num){
//     if(num <=1)  return false;

//     for(i=2; i <= Math.sqrt(num); i++){
//         if(num % i == 0){
//             return false;
//         }
//     }
//     return true;
// }

// const isPrime = (num) => {
//     if (num <= 1) return false;

//     for (let i = 2; i <= Math.sqrt(num); i++) {
//         if (num % i === 0) return false;
//     }

//     return true;
// };

// console.log(isPrime(7));  // true
// console.log(isPrime(10));






// const speak = function(name = "Vrunda"){
//     console.log("Good day : " + name );
    
// }

// speak("ABC" , "x");



// const myFunc = (callbackFun) =>{

//     console.log(callbackFun);
    
//     let val = 20;
//     callbackFun(val);
// }

// myFunc(function(value) {
//     console.log(value);
    
// });


// myFunc(val => {console.log(val);
// })



// let players = ['Saurav' , 'Sachin' , "VVS" , "Yuvraj" , 20 , 3.5 , true]

// players.forEach((v) => console.log(v))


// players.forEach((player , indx ) => console.log(indx , player))


// let user = {
//     name : "Vrunda",
//     age : 20,
//     email : "abc@gmail.com",
//     blogs : [{
//         title : "C" ,
//         likes : 100,
//         dislikes : 10
//     },{
//         forwards : 100
//     } ,
//     {
//      title : "Java",
//      likes  : 20,
//      dislikes : 2
//     } ],
//     location : "Rajkot",

//     login : () => { console.log(user.name +  " logged in")},

//     logout : function() { console.log(this.name + " logged out...");
//     }
// }

// console.log(user);

// console.log(user.blogs.forEach(b) => {console.log(b)})

// console.log(user.name);

// user.pincode = 360005

// console.log(user);

// const key = [location]

// console.log(user.key)

// console.log(user[key]);

// user.login()

// user.logout()



// console.log("first");
// setTimeout(2000);
// console.log("second");
// console.log("third");


// callback (function inside parameter to another function)

// const fun1 = (callback) =>{
//     console.log("func 1");
//     callback()
// }

// const fun2 = () =>{
//     console.log("func 2");
// }

// // a complete definition of another function as parameter
// fun1(() => {
//     console.log("this is callback");
// })



//set timeout --> first parameter of settimeout is call back function and 
// --> second is time (ms)

// console.log("first");
// setTimeout(() => {
//     console.log("seconde ==> set timeout...")
// } , 2000)
// console.log("second");



// such type of senario will be handled by callback function
// const loginUser= (email  , password , cb) =>{
//     setTimeout(() => {
//         cb( email);
//     } , 2000)
// }

// const getVideos = (email , cb) =>{
//     setTimeout(() => {
//     cb( ["video 1" , "video 2" , "video 3"])
//     }, 2000)
// }


// const getActor = (video , cb ) =>{
//     setTimeout(() => {
//     cb("ABC")
//     }, 1000)
// }


// // callback hell or crismas tree
// loginUser("abc@gmail.com" , 123 , (email) => {
//     console.log(email);
//      getVideos(email , (videos) => {
//         console.log(videos);
//         getActor(videos[0] , (actName) => {
//             console.log(actName);
//         })
//     })    
// })






/// promises 

// javascript class => promise (either success or failed)
// successfull => resolve()
// failed => reject()
// pending()


// const myPromise = new Promise((resolve ,  reject) => {
//     let marks
//     if(marks > 80){
//         resolve("Bike")
//     }else{
//         reject("Better lusk next time...")
//     }
// })


// myPromise
// .then((gift) => {console.log(gift);
// })
// .catch((msg) => {console.log(msg);
// })



// const myPromise = (marks) => {
//     return new Promise((resolve ,  reject) => {
//     if(marks > 80){
//         resolve("Bike")
//     }else{
//         reject("Better lusk next time...")
//     }
// })
// }


// myPromise(90)
// .then((gift) => {console.log(gift);
// })
// .catch((msg) => {console.log(msg);
// })


// const loginUser = (email , password) => {
//     return new Promise((resolve , reject) => {
//         setTimeout(() => {
//             if(email === "abc@gmail.com" && password === 123){
//                 resolve(email)
//             }else{
//                 reject()
//             }
//         })
//     } , 1000)
// }



// const getVideos = (email) => {
//     return new Promise((resolve , reject) => {
//         setTimeout(() => {
//             if(email){
//             resolve(["video 1" , "video 2" , "video 3"])
//             }else{
//                 log("videos not found...")
//             }

//         })
//     } , 1000)
// }


// const getActor = (video) =>{
//     setTimeout(() => {
//         if(email)
//         resolve("ABC")
//     }, 1000)
// }



// loginUser("abc@gmail.com" , 123)
// .then((email) =>{
//     console.log(email);
//     return getVideos(email)
// })
// .then((videos) => {
//     console.log(videos);
//     return getActor(videos[0])
// })
// .then((actName) => {
//     console.log(actName);
// })
// .catch((msg) => {console.log("invalid...");
// })



// *** Async/Await ***

function login(username, password) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(username);
        }, 2000);
    });
}

function getVideos(username) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(["video1", "video2", "video3"]);
        }, 5000);
    });
}

function getActor(video) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve("Akshay Kumar");
        }, 3000);
    });
}

const getUserDetail = async() =>{
    try{
    const email = await login("abc@gmail.com" , 123)
    console.log(email);
    const videos =await getVideos(email)
    console.log(videos);
    const actName = await getActor(Promise.any(videos))
    console.log(actName);
    }
    catch(err){
        console.log(err);
    }
}


getUserDetail()





























































































