async function requireRole(role){
    const response = await fetch(
        farmlinkApiUrl("/auth/me"),
        {
            credentials: "include"
        }
    );

    if(!response.ok){
        window.location.replace("../index.html")
        return 
    }
    
    const user = await response.json();

    if(user.role != role){
        window.location.replace("../index.html");
    }
}